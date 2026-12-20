package org.oxerr.spring.security.guest.samples.helloworld;

import org.oxerr.spring.security.guest.config.annotation.web.configurers.GuestConfigurer;
import org.oxerr.spring.security.guest.core.userdetails.GuestUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, GuestUserDetailsService guestUserDetailsService)
			throws Exception {
		http
			.authorizeHttpRequests(authorize -> authorize
				.anyRequest().permitAll())
			.with(new GuestConfigurer<>(guestUserDetailsService), guest -> guest
				.permitAll());
		return http.build();
	}

}
