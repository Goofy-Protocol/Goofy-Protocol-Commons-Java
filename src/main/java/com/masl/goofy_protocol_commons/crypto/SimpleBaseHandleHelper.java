package com.masl.goofy_protocol_commons.crypto;

import com.masl.goofy_protocol_commons.dto.fids.response.HandleLookupDto;
import com.masl.goofy_protocol_commons.properties.BaseGeneralProperties;
import com.masl.goofy_protocol_core.crypto.connected.GenericHandleCrypto;
import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import com.masl.goofy_protocol_core.crypto.connected.HandleCryptoHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.*;

@Slf4j
// TODO: Make a derived class & give it the @Component
public abstract class SimpleBaseHandleHelper implements HandleCryptoHelper {
    protected final RestClient restClient = RestClient.create();
    protected final BaseGeneralProperties generalProperties;

    public static final String[] supportedFidsProtocols = new String[] { "https://", "http://" };

    public SimpleBaseHandleHelper(BaseGeneralProperties generalProperties) {
        this.generalProperties = generalProperties;
    }

    // Load Word List (Currently ~15000 Entries)
    // Stored in resources/data/handle_words.json
    @Override
    synchronized public List<String> loadWordList() {
        return HandleCrypto.loadWordListFromResources();
    }

    public HandleLookupDto attemptLookup(String handle) {
        return attemptLookup(handle, 0);
    }

    // TODO: Test
    protected HandleLookupDto attemptLookup(String handle, int cDepth) {
        if (cDepth > 10) {
            log.warn("Max lookup depth reached for handle {} at depth {}", handle, cDepth);
            return null;
        }

        String strippedHandle = GenericHandleCrypto.stripPotentialDomainFromHandle(handle);
        String optDomain = GenericHandleCrypto.getPotentialDomainFromHandle(handle);

        // Unknown
        if (optDomain == null)
            return null;

        log.debug("Attempting to look up handle {} at domain {}", strippedHandle, optDomain);
        for (var protocol : supportedFidsProtocols) {
            try {
                // TODO: Disable local IP Addresses / Domains / localhost if not in dev mode
                HandleLookupDto lookupDto = restClient.get()
                        .uri(protocol + optDomain + "/fids-api/user/lookup/" + strippedHandle)
                        .retrieve()
                        .body(HandleLookupDto.class);

                if (lookupDto != null && strippedHandle.equals(lookupDto.getHandle()) &&  lookupDto.getPubKey() != null && !lookupDto.getPubKey().isBlank()) {
                    if (lookupDto.isRegisteredHere() && (lookupDto.getHandleDomain() == null || optDomain.equalsIgnoreCase(lookupDto.getHandleDomain()))) {
                        log.debug("Successfully looked up handle {} at domain {}: {}", strippedHandle, optDomain, lookupDto.getPubKey());
                        return lookupDto;
                    } else if (lookupDto.getHandleDomain() != null) {
                        log.debug("Handle is at home somewhere else, continuing lookup for handle {} at domain {}: {}", strippedHandle, optDomain, lookupDto.getHandleDomain());
                        return attemptLookup(strippedHandle + "@" + lookupDto.getHandleDomain(), cDepth + 1);
                    }
                } else {
                    log.warn("Handle {} at domain {} returned no public key", strippedHandle, optDomain);
                }
            } catch (RestClientException e) {
                log.info("Failed to look up handle {} at domain {}: {}", strippedHandle, optDomain, e.getMessage());
            } catch (Exception e) {
                log.warn("Unexpected error while looking up handle {} at domain {}: {}", strippedHandle, optDomain, e.getMessage());
            }
        }
        return null;
    }


    // Check internal Storage / DBs for potential Mappings
    public abstract String tryGetPubSplitKeyFromUser(String handle);
    /*
        User maybeUser = userRepository.findByHandle(strippedHandle);
        if (maybeUser != null)
            return maybeUser.getPubSplitKey();
    */

    // Potentially yoink domain from Cache
    public abstract String tryGetDomainFromCache(String handle);
    /*
        CachedKeyHandleEntry entry = cachedKeyHandleRepository.findByHandle(strippedHandle);
        if (entry != null && entry.getHandleDomain() != null) {
            optDomain = entry.getHandleDomain();
            log.debug("Found cached domain {} for handle {}", optDomain, strippedHandle);
        }
    */


    @Override
    public String lookupPubSplitKeyForHandleExternally(String handle) {
        String strippedHandle = GenericHandleCrypto.stripPotentialDomainFromHandle(handle);
        String optDomain = GenericHandleCrypto.getPotentialDomainFromHandle(handle);

        // Check internal Storage / DBs for potential Mappings
        String maybeKey = tryGetPubSplitKeyFromUser(strippedHandle);
        if (maybeKey != null)
            return maybeKey;

        // Potentially yoink domain from Cache
        if (optDomain == null) {
            optDomain = tryGetDomainFromCache(strippedHandle);
            if (optDomain != null)
                log.debug("Found cached domain {} for handle {}", optDomain, strippedHandle);
        }

        // Unknown
        if (optDomain == null)
            return null;

        // Avoid potential loop
        if (generalProperties.getDomain().equals(optDomain) || generalProperties.getDomainHost().equals(optDomain)) {
            log.debug("Skipping external lookup for handle {} at domain {} because it is our own domain", strippedHandle, optDomain);
            return null;
        }

        // Attempt Look up
        var res = attemptLookup(handle);
        return res == null ? null : res.getPubKey();
    }
}
