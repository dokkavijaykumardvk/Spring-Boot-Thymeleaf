package com.Vijay.Client_Hub.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration     //   http://localhost:2002/login

public class SecurityConfig {

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private ClientUserDetailsService clientUserDetailsService;

	@Bean
	public UserDetailsService userDetailsService() {
		return clientUserDetailsService;

	}

	@Bean
	AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider =
				new DaoAuthenticationProvider(clientUserDetailsService);
		
		provider.setPasswordEncoder(passwordEncoder);
		return provider;
	}

	 @Bean
	    SecurityFilterChain securityFilterChain(HttpSecurity http)
	            throws Exception {

	        http
	            .csrf(csrf -> csrf.disable())

	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers(
	                    "/",
	                    "/login",
	                    "/signup",
	                    "/register",
	                    "/css/**",
	                    "/js/**",
	                    "/images/**"
	                ).permitAll()
	                .anyRequest().authenticated()
	            )

	            .formLogin(login -> login
	                .loginPage("/login")
	                .loginProcessingUrl("/login")
	                .defaultSuccessUrl("/dashboard", true)
	                .failureUrl("/login?error=true")
	                .permitAll()
	            )

	            .logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/login?logout=true")
	                .permitAll()
	            );

	        return http.build();
	    }
	}