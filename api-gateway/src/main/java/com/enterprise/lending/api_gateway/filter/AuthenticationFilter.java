package com.enterprise.lending.api_gateway.filter;

import com.enterprise.lending.api_gateway.util.JWTUtil;
import jakarta.ws.rs.core.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;

@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {


    @Autowired
    private RouteValidator validator;

    @Autowired
    private JWTUtil jwtUtil;

    public AuthenticationFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return ((exchange, chain) -> {

            // 1. Check token is needed or not
            if (validator.isSecured.test(exchange.getRequest())) {

                // 2. check authorization header is
                if (exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION) == null) {
                    throw new RuntimeException("Missing authorization header!");
                }

                // 3. Extract token from  header
                String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
                if (authHeader != null && authHeader.startsWith("Bearer ")) {
                    authHeader = authHeader.substring(7);
                }

                // 4. Validate the token
                try {
                    jwtUtil.validateToken(authHeader);

                    String role = jwtUtil.getAllClaims(authHeader).get("role", String.class);

                    String path = exchange.getRequest().getURI().getPath();
                    String method = exchange.getRequest().getMethod().name();

                    if (path.startsWith("/api/books") && (method.equals("POST") || method.equals("PUT") || method.equals("DELETE"))) {
                        // Toh uska role strictly "ADMIN" hona chahiye!
                        if (!"ADMIN".equals(role)) {
                            System.out.println("Access Denied! Bouncer blocked a non-admin user.");
                            throw new RuntimeException("Access Denied! Sirf Admin books add kar sakta hai.");
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Invalid Token!");
                    throw new RuntimeException("Unauthorized access to application!");
                }
            }
            // 5.If all alright
            return chain.filter(exchange);
        });
    }

    public static class Config {
    }
}
