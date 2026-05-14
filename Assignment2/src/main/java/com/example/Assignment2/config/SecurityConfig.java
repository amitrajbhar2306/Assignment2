package com.example.Assignment2.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf->csrf.disable())
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/api/auth/**").permitAll()
//                                .requestMatchers("/api/products/**").permitAll()
//                                .requestMatchers("/api/cart/**").permitAll()
//                                .requestMatchers("/api/address/**").permitAll()
//                                .requestMatchers("/api/categories/**").permitAll()
//                                .requestMatchers("/api/orders/**").permitAll()
//                                .requestMatchers("/api/admin/**").permitAll()
//                                .requestMatchers("/test/**").hasRole("USER")
////                        .requestMatchers("/api/auth/**").hasRole("USER")
////                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
//                        .anyRequest().authenticated()
//                )
//                .userDetailsService(userDetailsService)
//                .httpBasic(Customizer.withDefaults())
//                .formLogin(form -> form.disable());
//
//        return http.build();
//    }


//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf->csrf.disable())
//                .authorizeHttpRequests(auth -> auth
//                                .requestMatchers("/api/auth/**").permitAll()
//                                .requestMatchers("/api/products/**").hasRole("USER")
//                        .requestMatchers("/api/categories/**").hasRole("USER")
//                                .anyRequest().authenticated()
//                )
//                .userDetailsService(userDetailsService)
//                .httpBasic(Customizer.withDefaults())
//                .formLogin(form -> form.disable());
//
//        return http.build();
//    }



    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/**").permitAll()
                        .requestMatchers(
                                "/api/cart/**",
                                "/api/address/**",
                                "/api/orders/**"
                        ).hasRole("USER")
                        .requestMatchers("/api/products/**").authenticated()
                        .requestMatchers("/api/categories/**").authenticated()
                        .anyRequest().authenticated()
                )

                .userDetailsService(userDetailsService)

                .httpBasic(Customizer.withDefaults())

                .formLogin(form -> form.disable());

        return http.build();
    }



    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
}
