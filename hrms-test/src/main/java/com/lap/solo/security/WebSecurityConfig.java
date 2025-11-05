package com.lap.solo.security;
 
import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.lap.solo.entity.Account.Role;
import com.lap.solo.service.HrmsUserDetailsService;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

	private final HrmsUserDetailsService userDetailsService;

	public WebSecurityConfig(HrmsUserDetailsService userDetailsService) {
		this.userDetailsService = userDetailsService;
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		return http
				.authorizeHttpRequests(authz -> authz
						.requestMatchers("/", "/home", "test", "/login", "/sign-up").permitAll()
						.requestMatchers("/resources/**").permitAll()
						.requestMatchers("/admin/**").hasAnyRole("ADMIN","HR")
						.requestMatchers("/em/**").hasAnyRole("ADMIN","HR","EMPLOYEE")
						.anyRequest().authenticated()
						)
				.formLogin(formLogin -> formLogin
						.loginPage("/login")
						.loginProcessingUrl("/login")
						.usernameParameter("email")
						.passwordParameter("password")
						.defaultSuccessUrl("/home",true))
				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/home")
						.invalidateHttpSession(true)
						.permitAll())
				.build();
	}
	
	@Bean
    AuthenticationManager authenticationManagerBean(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
        return authenticationManagerBuilder.build();
    }

//	@Bean
//    UserDetailsService userDetailsService() {
//            UserDetails user = User.withUsername("user")
//                    .password("12345")
//                    .roles("USER")
//                    .build();
//            return new InMemoryUserDetailsManager(user);
//    }

}
