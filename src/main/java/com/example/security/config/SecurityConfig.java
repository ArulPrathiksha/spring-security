package com.example.security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.example.security.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
        @Autowired
        private CustomUserDetailsService customUserDetailsService;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) {
                return http
                                .csrf(csrf -> csrf.disable())
                                // .authorizeHttpRequests(auth -> auth
                                // .requestMatchers("/").permitAll()
                                // .requestMatchers("/orders/**").hasAnyRole("ADMIN", "USER")
                                // .requestMatchers("/admin/**").hasAnyRole("ADMIN")
                                // .anyRequest().authenticated())
                                .httpBasic(Customizer.withDefaults())
                                .build();

        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return NoOpPasswordEncoder.getInstance();
        }

        // @Bean
        // public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder)
        // {
        // UserDetails user1 = User.withUsername("user1")
        // .password(passwordEncoder.encode("user1"))
        // .roles("ADMIN")
        // .build();
        // UserDetails user2 = User.withUsername("user2")
        // .password(passwordEncoder.encode("user2"))
        // .roles("USER")
        // .build();
        // return new InMemoryUserDetailsManager(user1, user2);
        // }

        // @Bean
        // public AuthenticationProvider authenticationProvider(CustomUserDetailsService
        // customUserDetailsService) {
        // DaoAuthenticationProvider provider = new
        // DaoAuthenticationProvider(customUserDetailsService);
        // provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        // return provider;
        // }
        @Bean
        public AuthenticationManager authenticationManager(
                        AuthenticationConfiguration configuration) throws Exception {
                return configuration.getAuthenticationManager();
        }

}
