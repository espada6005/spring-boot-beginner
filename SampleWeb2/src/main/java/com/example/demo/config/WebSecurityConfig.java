package com.example.demo.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

import com.example.demo.constant.UrlConst;
import com.example.demo.filter.CustomFilter;

import lombok.RequiredArgsConstructor;

/**
 * Spring Securityカスタマイズ用
 * 
 * @author yua48
 * 
 */
@EnableWebSecurity
@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {

	/** パスワードエンコーダー */
	private final PasswordEncoder passwordEncoder;

	/** ユーザー情報取得Service */
	private final UserDetailsService userDetailsService;

	/** メッセージ取得 */
	private final MessageSource messageSource;

	/**	ユーザー名のname属性 */
	private final String USERNAME_PARAMETER = "loginId";

	/**
	 * Spring Security カスタマイズ用
	 * 
	 * @param http カスタマイズパラメータ
	 * @return　カスタマイズ結果
	 * @throws Exception 予期せぬ例外
	 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationConfiguration authenticationConfiguration)
			throws Exception {

		http.addFilterBefore(customFilter(authenticationConfiguration), UsernamePasswordAuthenticationFilter.class)
				.authorizeHttpRequests(
						authorize -> authorize.requestMatchers(UrlConst.NO_AUTHENTICATION).permitAll()
								.anyRequest().authenticated())
				.formLogin(login -> login.loginPage(UrlConst.LOGIN))
				//						.defaultSuccessUrl(UrlConst.MENU)
				//						.usernameParameter(USERNAME_PARAMETER))
				.logout(logout -> logout.logoutSuccessUrl(UrlConst.LOGIN));

		return http.build();
	}

	/**
	 * Provider定義
	 * 
	 * @return　カスタマイズProvider情報
	 */
	@Bean
	AuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder);
		provider.setMessageSource(messageSource);

		return provider;
	}

	private AuthenticationSuccessHandler successHandler() {
		var successHnadler = new SavedRequestAwareAuthenticationSuccessHandler();
		//		var successHnadler = new SimpleUrlAuthenticationSuccessHandler();
		successHnadler.setDefaultTargetUrl(UrlConst.MENU);
		//		successHnadler.setAlwaysUseDefaultTargetUrl(true);
		return successHnadler;
	}

	private AuthenticationFailureHandler failureHandler() {
		var failureHandler = new SimpleUrlAuthenticationFailureHandler();
		failureHandler.setDefaultFailureUrl("/login?error");
		return failureHandler;
	}

	private CustomFilter customFilter(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		var customFilter = new CustomFilter();
		customFilter.setAuthenticationManager(authenticationConfiguration.getAuthenticationManager());
		customFilter.setUsernameParameter(USERNAME_PARAMETER);
		customFilter.setAuthenticationSuccessHandler(successHandler());
		customFilter.setAuthenticationFailureHandler(failureHandler());
		customFilter.setSecurityContextRepository(new HttpSessionSecurityContextRepository());

		return customFilter;
	}

}
