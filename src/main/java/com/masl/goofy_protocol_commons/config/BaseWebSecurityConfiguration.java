package com.masl.goofy_protocol_commons.config;

import com.masl.goofy_protocol_commons.auth.BaseGoofyAuthFilter;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.jcajce.provider.BouncyCastlePQCProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.security.Security;

// TODO: Make a derived class & give it the @Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
public abstract class BaseWebSecurityConfiguration {

    protected final BaseGoofyAuthFilter baseGoofyAuthFilter;
    protected final Environment env;

    public BaseWebSecurityConfiguration(BaseGoofyAuthFilter baseGoofyAuthFilter, Environment env) {
        this.baseGoofyAuthFilter = baseGoofyAuthFilter;
        this.env = env;

        // Set up Bouncy Castle globally
        Security.addProvider(new BouncyCastleProvider());
        Security.addProvider(new BouncyCastlePQCProvider());
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOriginPattern("*");
        config.addAllowedMethod("*");
        config.addAllowedHeader("*");
        config.setAllowCredentials(false);
        config.setMaxAge(360000L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    public abstract HttpSecurity doFilter(HttpSecurity http, boolean testProfile, boolean devProfile);
    /*
    http
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(auth -> {
            // Only for integration tests
            if (testOnly) {
                auth
                    .requestMatchers("/fids-api/test/**").permitAll();
            }

            // Only for dev or integration tests
            if (testOrDev) {
                auth
                    .requestMatchers("/h2-console/**").permitAll()
                    .requestMatchers("/swagger-ui.html").permitAll()
                    .requestMatchers("/swagger-ui/**").permitAll()
                    .requestMatchers("/v3/api-docs/**").permitAll();

                // H2-Console
                http.headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));
            }

            // Streaming Responses
            auth.dispatcherTypeMatchers(DispatcherType.ASYNC).permitAll();

            // Default values
            auth
                .requestMatchers("/").permitAll() // Redirect to Frontend
                .requestMatchers("/short/**").permitAll() // Short Frontend Redirects
                .requestMatchers("/fids-api/general/**").permitAll() // General Info of FIDS Server
                .requestMatchers("/fids-api/register/**").permitAll() // Registration of Users
                .requestMatchers("/fids-api/user/**").permitAll() // User Info, Lookup, Export, etc.
                .requestMatchers("/fids-api/redirect/**").permitAll() // Redirect Links for Service Login/Config/Access

                .requestMatchers("/fids-api/login-storage/**").permitAll() // Password/Keypair Storage
                .requestMatchers("/fids-api/identity-storage/**").hasRole(FidsRoles.OUTSIDE_ENTITY) // Identity Keypair Storage for Services.

                .requestMatchers("/fids-api/service-entry/**").hasRole(FidsRoles.REGISTERED_IDENTITY) // Service Entry Configuration

                // TODO: Potentially change if I decide that access requests for public content do not need to be signed
                .requestMatchers("/fids-api/service-bucket/**").hasRole(FidsRoles.OUTSIDE_ENTITY) // Service Bucket Access
                .requestMatchers("/fids-api/service-table/**").hasRole(FidsRoles.OUTSIDE_ENTITY) // Service Table Access

                .requestMatchers("/fids-api/admin/**").hasRole(FidsRoles.ADMIN)
                .anyRequest().hasRole(FidsRoles.ADMIN);
        }
    );
    */

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        boolean test = env.acceptsProfiles(Profiles.of("test"));
        boolean dev = env.acceptsProfiles(Profiles.of("dev"));

        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(AbstractHttpConfigurer::disable);

        http = doFilter(http, test, dev);

        http.addFilterBefore(baseGoofyAuthFilter, BasicAuthenticationFilter.class);
        return http.build();
    }
}

