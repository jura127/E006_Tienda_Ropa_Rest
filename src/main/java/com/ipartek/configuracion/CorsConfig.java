package com.ipartek.configuracion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

	@Value("${app.cors.allowed-origins:}")
	private String allowedOrigins;

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				List<String> patterns = new ArrayList<>();

				if (allowedOrigins != null && !allowedOrigins.isBlank()) {
					Arrays.stream(allowedOrigins.split(","))
							.map(String::trim)
							.filter(s -> !s.isEmpty())
							.forEach(patterns::add);
				}

				patterns.add("http://localhost:*");
				patterns.add("http://127.0.0.1:*");
				patterns.add("http://192.168.*.*:*");

				registry.addMapping("/api/**")
						.allowedOriginPatterns(patterns.toArray(String[]::new))
						.allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
						.allowedHeaders("*")
						.allowCredentials(true);
			}
		};
	}
}