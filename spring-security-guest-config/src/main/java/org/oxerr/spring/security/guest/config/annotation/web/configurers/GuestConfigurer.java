package org.oxerr.spring.security.guest.config.annotation.web.configurers;

import org.oxerr.spring.security.guest.authentication.GuestAuthenticationProvider;
import org.oxerr.spring.security.guest.core.userdetails.GuestUserDetailsService;
import org.oxerr.spring.security.guest.web.authentication.GuestAuthenticationFilter;
import org.springframework.security.config.annotation.web.HttpSecurityBuilder;
import org.springframework.security.config.annotation.web.configurers.AbstractAuthenticationFilterConfigurer;
import org.springframework.security.web.authentication.AnonymousAuthenticationFilter;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

public final class GuestConfigurer<H extends HttpSecurityBuilder<H>>
		extends AbstractAuthenticationFilterConfigurer<H, GuestConfigurer<H>, GuestAuthenticationFilter> {

	private final GuestUserDetailsService guestUserDetailsService;

	public GuestConfigurer(GuestUserDetailsService guestUserDetailsService) {
		super(new GuestAuthenticationFilter(), "/");
		this.guestUserDetailsService = guestUserDetailsService;
	}

	@Override
	protected RequestMatcher createLoginProcessingUrlMatcher(String loginProcessingUrl) {
		return PathPatternRequestMatcher.pathPattern("/");
	}

	@Override
	public void init(H http) {
		super.init(http);

		GuestAuthenticationProvider guestAuthenticationProvider = new GuestAuthenticationProvider(
				guestUserDetailsService);
		postProcess(guestAuthenticationProvider);
		http.authenticationProvider(guestAuthenticationProvider);
	}

	@Override
	public void configure(H http) {

		// Make sure the filter be registered in
		// org.springframework.security.config.annotation.web.builders.FilterComparator
		http.addFilterBefore(getAuthenticationFilter(), AnonymousAuthenticationFilter.class);

		super.configure(http);
	}

}
