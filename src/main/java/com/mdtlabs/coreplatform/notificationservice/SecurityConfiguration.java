package com.mdtlabs.coreplatform.notificationservice;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.mdtlabs.coreplatform.commonservice.AuthenticationFilter;
import com.mdtlabs.coreplatform.commonservice.common.Constants;

import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.provider.jdbctemplate.JdbcTemplateLockProvider;

/**
 * <p>
 * Authentication has been done here for this service.
 * </p>
 * 
 * @author Vigneshkumar Created on 30 Jun 2022
 */
@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

	@Bean
	public LockProvider lockProvider(JdbcTemplate dataSource) {
		return new JdbcTemplateLockProvider(dataSource);
	}

	/**
	 * This method is used to filter request.
	 *
	 * @param http - http request
	 * @return SecurityFilterChain - security filter chain
	 * @throws Exception - exception
	 */
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http, AuthenticationFilter authenticationFilter)
			throws Exception {
		authenticationFilter.setServiceName(Constants.NOTIFICATION_SERVICE);
		http.cors(cors -> cors.configurationSource(r -> {
			CorsConfiguration configuration = new CorsConfiguration();
			configuration.setAllowedOrigins(Arrays.asList("*"));
			configuration.setAllowedMethods(Arrays.asList("*"));
			configuration.setAllowedHeaders(Arrays.asList("*"));
			return configuration;
		})).authorizeHttpRequests((requests) -> requests.anyRequest().authenticated())
		.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class)
		.exceptionHandling((exception) -> exception
				.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
		.sessionManagement((session) -> {
			session.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
		}).csrf((csrf) -> {
			csrf.disable();
		}).httpBasic(Customizer.withDefaults());
		return http.build();
	}

	/**
	 * This method is used to define custom definition for api Swagger.
	 *
	 * @return OpenApi configuration
	 */
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title(Constants.NOTIFICATION_SERVICE_OPENAPI_TITLE).version(Constants.OPEN_API_VERSION))
				.components(new Components()
						.addSecuritySchemes(Constants.TENANT_COLUMN_NAME,
								new SecurityScheme().type(SecurityScheme.Type.APIKEY).in(SecurityScheme.In.HEADER)
										.name(Constants.HEADER_TENANT_ID))
						.addSecuritySchemes(Constants.AUTHORIZATION_HEADER,
								new SecurityScheme().type(SecurityScheme.Type.APIKEY).in(SecurityScheme.In.HEADER)
										.name(Constants.AUTHORIZATION)))
				.addSecurityItem(new SecurityRequirement().addList(Constants.AUTHORIZATION_HEADER,
						Constants.TENANT_COLUMN_NAME));
	}
}
