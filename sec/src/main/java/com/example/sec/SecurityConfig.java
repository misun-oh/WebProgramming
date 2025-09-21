package com.example.sec;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;

import com.example.sec.security.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		System.out.println("======   securityFilterChain");
		http
			.csrf(csrf->csrf
		            .csrfTokenRepository(new HttpSessionCsrfTokenRepository()) // ✅ 핵심 포인트
)
			.authorizeHttpRequests((authorize) -> authorize
					.requestMatchers("/", "/access-denied").permitAll()
					.requestMatchers("/admin/**").hasRole("ADMIN")
					.requestMatchers("/user/**").hasRole("USER")
					.anyRequest().authenticated()
			)
			.logout(logout -> logout
					.logoutUrl("/logout")
					.logoutSuccessUrl("/login?logout")
					.invalidateHttpSession(true)
					.deleteCookies("JSESSIONID")
					.permitAll())
					
			//.httpBasic(Customizer.withDefaults())
			.formLogin(t -> t.loginPage("/login")
								.permitAll());
			
		http
			.exceptionHandling(ex -> 
				ex.accessDeniedHandler((request, response, accessDeniedException) -> {
					System.out.println("권한 오류 : " + accessDeniedException.getMessage());
				})
				
				
				.accessDeniedPage("/access-denied")
			);
			

		return http.build();
	}
	
	@Bean
	CustomUserDetailsService customUserDetailsService() {
		System.out.println("=====test");
		return new CustomUserDetailsService();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
//	@Bean
//	UserDetailsManager users(DataSource dataSource) {
//		UserDetails user = User.builder()
//			.username("user")
//			.password("$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW")
//			.roles("USER")
//			.build();
//		UserDetails admin = User.builder()
//			.username("admin")
//			.password("$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW")
//			.roles("USER", "ADMIN")
//			.build();
//		
//		JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
//		users.deleteUser("user");
//		users.deleteUser("admin");
//		users.createUser(user);
//		users.createUser(admin);
//		
//		return users;
//	}
	
}
