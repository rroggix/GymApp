package com.example.demo.config;

import com.example.demo.model.enums.UserRoles;
import com.example.demo.service.impl.UserDetailsServiceImpl;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.context.DelegatingSecurityContextRepository;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.RequestAttributeSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

@Configuration
public class SecurityConfig {

    private final UserDetailsServiceImpl userDetailsService;

    public SecurityConfig(UserDetailsServiceImpl userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, SecurityContextRepository securityContextRepository) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()
                        .requestMatchers("/favicon", "/error").permitAll()
                        .requestMatchers(
                                "/userSecurity/login",
                                "/userSecurity/login-error",
                                "/userSecurity/register"
                        ).permitAll()
                        .requestMatchers("/admin/**").hasRole(UserRoles.ADMIN.name())
                        .requestMatchers("/users/**", "/payment/**")
                                .hasAnyRole(UserRoles.MODERATOR.name(), UserRoles.ADMIN.name())
                        .requestMatchers(
                                "/",
                                "/trainer/**",
                                "/schedule/**",
                                "/booking/**",
                                "/membership/**",
                                "/user/profile"
                        ).hasAnyRole(UserRoles.USER.name(), UserRoles.MODERATOR.name(), UserRoles.ADMIN.name())
                        .anyRequest().authenticated()
                )
                .userDetailsService(username -> userDetailsService.loadUserByLogin(username))
                .formLogin(formLogin -> formLogin
                        .loginPage("/userSecurity/login")
                        .usernameParameter(UsernamePasswordAuthenticationFilter.SPRING_SECURITY_FORM_USERNAME_KEY)
                        .passwordParameter(UsernamePasswordAuthenticationFilter.SPRING_SECURITY_FORM_PASSWORD_KEY)
                        .defaultSuccessUrl("/", true)
                        .failureForwardUrl("/userSecurity/login-error")
                )
                .logout(logout -> logout
                        .logoutUrl("/userSecurity/loggout")
                        .logoutSuccessUrl("/userSecurity/login?logout=true")
                        .invalidateHttpSession(true)
                )
                .securityContext(securityContext -> securityContext
                        .securityContextRepository(securityContextRepository)
                );

        return http.build();
    }

    @Bean
    public SecurityContextRepository securityContextRepository() {
        return new DelegatingSecurityContextRepository(
                new RequestAttributeSecurityContextRepository(),
                new HttpSessionSecurityContextRepository()
        );
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
