package com.enterprise.lending.api_gateway;

import com.enterprise.lending.api_gateway.filter.AuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

	@Autowired
	private AuthenticationFilter filter;

	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()
				// Book Service (Secured)
				.route("book-service", r -> r.path("/api/books/**")
						.filters(f -> f.filter(filter.apply(new AuthenticationFilter.Config())))
						.uri("lb://BOOK-SERVICE"))

				// Borrow Service (Secured)
				.route("borrow-service", r -> r.path("/api/borrow/**")
						.filters(f -> f.filter(filter.apply(new AuthenticationFilter.Config())))
						.uri("lb://BORROW-SERVICE"))

				// User Service (Khula Rasta - Routing handled by RouteValidator inside Filter)
				.route("user-service", r -> r.path("/api/users/**")
						.uri("lb://USER-SERVICE"))
				.build();
	}
}
