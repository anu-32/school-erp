package com.erp.school_erp.security;

	import org.springframework.context.annotation.Bean;
	import org.springframework.context.annotation.Configuration;
	import org.springframework.security.config.Customizer;
	import org.springframework.security.web.SecurityFilterChain;
	import org.springframework.security.config.annotation.web.builders.HttpSecurity;

	@Configuration
	public class SecurityConfig {

	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http)
	            throws Exception {

	        http
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers(
	                    "/users/**",
	                    "/swagger-ui/**",
	                    "/v3/api-docs/**"
	                ).permitAll()
	                .anyRequest().authenticated()
	            )
	            .httpBasic(Customizer.withDefaults());

	        return http.build();
	    }
	}

