package it.ariaspa.poas.app.configs;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.session.CompositeSessionAuthenticationStrategy;
import org.springframework.security.web.authentication.session.RegisterSessionAuthenticationStrategy;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;
import org.springframework.security.web.authentication.session.SessionFixationProtectionStrategy;
import org.springframework.security.web.session.ConcurrentSessionFilter;
import org.springframework.security.web.session.SimpleRedirectSessionInformationExpiredStrategy;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;

@Configuration
@EnableWebSecurity
public class ApplicationSecurityConfig {
	@Autowired
	private AuthenticationConfiguration authenticationConfiguration;
	
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
		httpSecurity
			.csrf()
			.and()
			.exceptionHandling()
				.authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint(SpringConstants.REQUEST_MAPPING_UNAUTHORIZED))
				.accessDeniedHandler(applicationAccessDeniedHandler())
			.and()
			.authorizeHttpRequests(authorize -> {
				authorize
					.requestMatchers(new AntPathRequestMatcher(SpringConstants.PATTERN_KEEPALIVE)).permitAll()
					.requestMatchers(new AntPathRequestMatcher(SpringConstants.PATTERN_STATIC)).permitAll()
					.requestMatchers(new AntPathRequestMatcher(SpringConstants.PATTERN_MAIN)).permitAll()
					.requestMatchers(new AntPathRequestMatcher(SpringConstants.PATTERN_UNAUTHORIZED)).permitAll()
					.requestMatchers(new AntPathRequestMatcher(SpringConstants.PATTERN_LOGOUT)).permitAll()
					.requestMatchers(new AntPathRequestMatcher(SpringConstants.PATTERN_JSP)).denyAll()
					.anyRequest().access(applicationAuthorizationManager());
			})
			.addFilterAt(applicationAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
			.addFilterAt(concurrentSessionFilter(), ConcurrentSessionFilter.class)
			.logout()
				.clearAuthentication(true)
				.invalidateHttpSession(true)
				.deleteCookies(GenericConstants.COOKIE_NAME_JSESSIONID)
				.logoutUrl(SpringConstants.REQUEST_MAPPING_LOGOUT)
				.logoutSuccessUrl(SpringConstants.REQUEST_MAPPING_LOGOUT)
			.and()
			.headers()
				.contentTypeOptions()
				.and().httpStrictTransportSecurity()
				.and().xssProtection()
				.and().cacheControl()
				.and().frameOptions();
		
        return httpSecurity.build();
    }
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
	    return authenticationConfiguration.getAuthenticationManager();
	}
	
	@Bean
	public AccessDeniedHandler applicationAccessDeniedHandler() {
		ApplicationAccessDeniedHandler applicationAccessDeniedHandler = new ApplicationAccessDeniedHandler();
		applicationAccessDeniedHandler.setErrorPage(SpringConstants.REQUEST_MAPPING_UNAUTHORIZED);
		
		return applicationAccessDeniedHandler;
	}
	
	@Bean
	public AuthorizationManager<RequestAuthorizationContext> applicationAuthorizationManager() {
		RequestMatcher[] globalRequestMatchers = new RequestMatcher[] {
			new AntPathRequestMatcher(SpringConstants.PATTERN_WELCOME),
			new AntPathRequestMatcher(SpringConstants.PATTERN_DOWNLOAD),
			new AntPathRequestMatcher(SpringConstants.PATTERN_UNFOUND)
		};
		
	    return new ApplicationAuthorizationManager(globalRequestMatchers);
	}
	
	@Bean
	public SessionRegistry sessionRegistry() {
		return new ApplicationSessionRegistry();
	}
	
	@Bean
	public ConcurrentSessionFilter concurrentSessionFilter() {
		return new ConcurrentSessionFilter(sessionRegistry(), new SimpleRedirectSessionInformationExpiredStrategy(SpringConstants.REQUEST_MAPPING_LOGOUT));
	}
	
	@Bean
	public ApplicationAuthenticationFilter applicationAuthenticationFilter() throws Exception {
		ApplicationAuthenticationFilter applicationAuthenticationFilter = new ApplicationAuthenticationFilter(SpringConstants.PATTERN_MAIN, HttpMethod.GET.name());
		applicationAuthenticationFilter.setAuthenticationSuccessHandler(new SimpleUrlAuthenticationSuccessHandler(SpringConstants.REQUEST_MAPPING_WELCOME));
		applicationAuthenticationFilter.setAuthenticationFailureHandler(new SimpleUrlAuthenticationFailureHandler(SpringConstants.REQUEST_MAPPING_UNAUTHORIZED));
		applicationAuthenticationFilter.setSessionAuthenticationStrategy(compositeSessionAuthenticationStrategy());
		applicationAuthenticationFilter.setAuthenticationManager(authenticationConfiguration.getAuthenticationManager());
		
        return applicationAuthenticationFilter;
	}
	
	@Bean
	public CompositeSessionAuthenticationStrategy compositeSessionAuthenticationStrategy() {
		ApplicationSessionAuthenticationStrategy applicationSessionControlAuthenticationStrategy = new ApplicationSessionAuthenticationStrategy(sessionRegistry());
		applicationSessionControlAuthenticationStrategy.setMaximumSessions(1);
		applicationSessionControlAuthenticationStrategy.setExceptionIfMaximumExceeded(false);
		
		SessionFixationProtectionStrategy sessionFixationProtectionStrategy = new SessionFixationProtectionStrategy();
		sessionFixationProtectionStrategy.setMigrateSessionAttributes(false);
		
		List<SessionAuthenticationStrategy> delegateAuthenticationRegistry = new ArrayList<>();
		delegateAuthenticationRegistry.add(applicationSessionControlAuthenticationStrategy);
		delegateAuthenticationRegistry.add(sessionFixationProtectionStrategy);
		delegateAuthenticationRegistry.add(new RegisterSessionAuthenticationStrategy(sessionRegistry()));
		
		return new CompositeSessionAuthenticationStrategy(delegateAuthenticationRegistry);
	}
}