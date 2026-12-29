package com.masl.goofy_protocol_commons.auth;

import com.masl.goofy_protocol_commons.exception.common.client.ContentTooLarge;
import com.masl.goofy_protocol_commons.exception.common.client.InvalidSignature;
import com.masl.goofy_protocol_commons.exception.common.server.PublicKeyLookupFailed;
import com.masl.goofy_protocol_core.crypto.connected.GenericHandleCrypto;
import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import com.masl.goofy_protocol_core.crypto.connected.request.BasicRequestValidator;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequestValidator;
import com.masl.goofy_protocol_core.crypto.exceptions.PubSplitKeyNotFound;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

// TODO: Make a derived class & give it the @Component
public abstract class BaseGoofyAuthFilter extends OncePerRequestFilter {
    protected final SignedRequestValidator validator = new BasicRequestValidator();
    protected final HandleCrypto handleCrypto;
    protected final int maxRequestSizeBytes;
    protected final boolean disableUniqueIdCheck;
    protected final HandlerExceptionResolver resolver;

    public BaseGoofyAuthFilter(HandleCrypto handleCrypto, Environment env,
            /*@Value("${goofy.auth.max-request-bytes}")*/ int maxRequestBytes,
            /*@Qualifier("handlerExceptionResolver")*/ HandlerExceptionResolver resolver) {
        this.handleCrypto = handleCrypto;
        this.disableUniqueIdCheck = env.acceptsProfiles(Profiles.of("test")); // Important for Perf Testing
        this.maxRequestSizeBytes = maxRequestBytes;
        this.resolver = resolver;
    }

    // Relevant for Services
    public abstract void updateDomainOfCachedKeyEntry(String strippedHandle, String handleWithDomain) throws PublicKeyLookupFailed;
    /*
        CachedKeyHandleEntry entry = cachedKeyHandleRepository.findByHandle(tempHandle);
        if (entry == null) // Should always have the entry
            throw new PublicKeyLookupFailed(tempHandle);

        // Update Entry
        var res = handleHelper.attemptLookup(tempBigHandle);
        if (res == null)
            throw new PublicKeyLookupFailed(tempHandle);
        if (res.getHandleDomain() != null)
            entry.setHandleDomain(res.getHandleDomain());
        cachedKeyHandleRepository.save(entry);
    */

    // For unsigned Requests
    public abstract BaseGoofyAuth createGuestAuth();

    // For signed Requests, important to give the correct roles here (ADMIN, REGISTERED_USER, IDENTITY, etc.)
    public abstract BaseGoofyAuth createAuthFromRequest(SignedRequest req, String strippedHandle);
    /*
        User user = userRepository.findByHandle(req.handle());
        boolean isIdentity = user != null; // Could have the Role be exclusive, but I'd rather explicitly check against it in the respective Endpoints to avoid misunderstandings
        boolean isUser = user != null;
        boolean isAdmin = user != null && user.isAdmin();
        boolean isRestricted = user != null && !user.isAdmin() && user.isRestricted();

        // Check if it's a Registered Identity
        if (!isUser) {
            IdentityStorageEntry identity = identityRepository.findByHandle(req.handle());
            isIdentity = identity != null;
        }

        SecurityContextHolder.getContext().setAuthentication(new BaseGoofyAuth(req, isIdentity, isUser, isAdmin, isRestricted));
    */

    public BaseGoofyAuth getGoofyAuthFromSignedRequest(Map<String, String> _headers, String method, String path, byte[] body, boolean allowGuests) throws PublicKeyLookupFailed, InvalidSignature {
        var headers = SignedRequest.fixHeaderCasing(_headers);

        // Check Headers
        if (!SignedRequest.hasAllRequestHeaders(headers)) {
            if (allowGuests)
                return createGuestAuth();
            else
                throw new InvalidSignature(SignedRequest.SignedRequestValidity.MISSING_PARTS);
        }

        // Parse Request
        SignedRequest req;
        try {
            req = SignedRequest.fromRequestHeaders(headers, method, path, body, handleCrypto);
        } catch (PubSplitKeyNotFound e) {
            throw new PublicKeyLookupFailed(e.handle);
        }

        // Extract Potential Domain
        String tempBigHandle = headers.get("X-Goofy-Handle");
        if (tempBigHandle != null) {
            String tempHandle = GenericHandleCrypto.stripPotentialDomainFromHandle(tempBigHandle);
            String tempDomain = GenericHandleCrypto.getPotentialDomainFromHandle(tempBigHandle);
            if (tempDomain != null) {
                updateDomainOfCachedKeyEntry(tempHandle, tempBigHandle);
            }
        }

        // Check Validity
        SignedRequest.SignedRequestValidity valid = req.isValid(handleCrypto, validator);
        if (!valid.equals(SignedRequest.SignedRequestValidity.VALID))
            throw new InvalidSignature(valid);

        // Invalidate ID
        if (!disableUniqueIdCheck)
            validator.invalidateUniqueId(req.uniqueId());

        // Get User Data and Create Authentication
        return createAuthFromRequest(req, req.handle());
    }

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain)  {
        try {
            Map<String, String> headers = Collections.list(request.getHeaderNames())
                    .stream().collect(Collectors.toMap(h -> h, request::getHeader));

            // If the Request is not signed, we don't need to check it
            if (!SignedRequest.hasAllRequestHeaders(headers)) {
                SecurityContextHolder.getContext().setAuthentication(createGuestAuth());
                filterChain.doFilter(request, response);
                return;
            }

            // Cache Request So body can be read without issues
            ContentCachingRequestWrapper _wrapped = new ContentCachingRequestWrapper(request, maxRequestSizeBytes);
            byte[] body = getBody(_wrapped);

            // Set Auth
            SecurityContextHolder.getContext().setAuthentication(getGoofyAuthFromSignedRequest(headers, request.getMethod(), request.getRequestURI(), body, false));

            // Fix Body for Filter
            RequestBodyContentWrapper wrapped = new RequestBodyContentWrapper(_wrapped, maxRequestSizeBytes);
            wrapped.prepareInputStream();

            // Continue
            filterChain.doFilter(wrapped, response);
        } catch (Exception e) {
            resolver.resolveException(request, response, null, e);
        }

        SecurityContextHolder.clearContext();
    }

    protected byte @NonNull [] getBody(ContentCachingRequestWrapper _wrapped) throws IOException, ContentTooLarge {
        byte[] body;
        try (var in = _wrapped.getInputStream()) {
            body = in.readNBytes(maxRequestSizeBytes + 1);

            // Read the remaining data without storing it
            // This is NEEDED FOR THE RESPONSE / ERROR HANDLING TO WORK PROPERLY (don't ask me why)
            byte[] buffer = new byte[8192];

            //noinspection StatementWithEmptyBody
            while (in.read(buffer) != -1);
        }

        if (body.length > maxRequestSizeBytes)
            throw new ContentTooLarge();
        return body;
    }
}
