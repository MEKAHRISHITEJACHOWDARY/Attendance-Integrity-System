package com.integritylabs.attendsecure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtAuthenticationFilter;


    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }
 @Bean
    public SecurityFilterChain securityFilterChain( 
            HttpSecurity http
    ) throws Exception {
        http
             .cors(Customizer.withDefaults())     
             .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // Public APIs
                .requestMatchers(
                "/api/v1/health",
                "/api/v1/auth/**",
                "/api/v1/qr/**",

                // Admin management APIs
                "/api/v1/students/**",
                "/api/v1/faculty/**",
                "/api/v1/subjects/**",
                "/api/v1/faculty-subjects/**" )
                .permitAll()
                .anyRequest()
                .authenticated()
            )
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            )
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}