package com.amaglesoftware.ems.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.amaglesoftware.ems.service.JWTAuthenticationFilter;
import com.amaglesoftware.ems.service.JwtAuthenticationEntryPoint;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JWTAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Bean
     SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())	
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(jwtAuthenticationEntryPoint))
                .authorizeHttpRequests(auth -> auth
//                		 .requestMatchers("/api/auth/**", "/api/employees/public/**", 
//                			      "/api/employees/addEmployee").permitAll()
                		.requestMatchers(HttpMethod.POST, "/api/employees/auth/signup").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employees/auth/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/employees/auth/get").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employees/personaldetails").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employees/employeedetails").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employees/educationdetails").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employees/bankdetails").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employees/address").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employees/documents").permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
     CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("*"));
        configuration.setAllowedMethods(List.of("*"));
        configuration.setAllowedHeaders(List.of("*"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}