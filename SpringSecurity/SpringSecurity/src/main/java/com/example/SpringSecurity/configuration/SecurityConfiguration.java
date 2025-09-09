package com.example.SpringSecurity.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.ArrayList;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       return http.csrf(customizer->customizer.disable())
               .authorizeHttpRequests(request->request.anyRequest().authenticated())
               .httpBasic(Customizer.withDefaults())
               .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
               .build();

    }
    @Bean
    public UserDetailsService userDetailsService(){
        List<UserDetails> users =new ArrayList<>();
        UserDetails user1= User
                .withDefaultPasswordEncoder()
                .username("Murali")
                .password("1999")
                .roles("user")
                .build();

        UserDetails user2= User
                .withDefaultPasswordEncoder()
                .username("Sankar")
                .password("1998")
                .roles("user")
                .build();
        UserDetails user3= User
                .withDefaultPasswordEncoder()
                .username("Mohan")
                .password("1997")
                .roles("user")
                .build();
        users.add(user1);
        users.add(user2);
        users.add(user3);
        return new InMemoryUserDetailsManager(users);

    }
}
