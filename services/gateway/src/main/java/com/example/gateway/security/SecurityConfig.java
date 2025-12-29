package com.example.gateway.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.reactive.config.EnableWebFlux;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(csrf->csrf.disable())
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/customers/**","/orders/**").authenticated()
                        .anyExchange().permitAll()
                )
                .oauth2ResourceServer(ord->ord.jwt(Customizer.withDefaults()))
                .build();
    }

}
