/*
 * package com.microservice.gateway.filter;
 * 
 * import org.springframework.cloud.gateway.filter.factory.
 * AbstractGatewayFilterFactory;
 * 
 * public class AuthenticationFilter extends
 * AbstractGatewayFilterFactory<AuthenticationFilter.Config>{
 * 
 * 
 * @Override public GatewayFilter apply(Config config) { return ((exchange,
 * chain) -> { if (validator.isSecured.test(exchange.getRequest())) { //header
 * contains token or not if
 * (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION))
 * { throw new RuntimeException("missing authorization header"); }
 * 
 * String authHeader =
 * exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0); if
 * (authHeader != null && authHeader.startsWith("Bearer ")) { authHeader =
 * authHeader.substring(7); } try { // //REST call to AUTH service //
 * template.getForObject("http://IDENTITY-SERVICE//validate?token" + authHeader,
 * String.class); jwtUtil.validateToken(authHeader);
 * 
 * } catch (Exception e) { System.out.println("invalid access...!"); throw new
 * RuntimeException("un authorized access to application"); } } return
 * chain.filter(exchange); });
 * 
 * 
 * public static class Config {
 * 
 * } }
 * 
 * Sample logic to apply custom reactive filter reactive filter 
 * @Component
public class JwtValidationFilter
        extends AbstractGatewayFilterFactory<JwtValidationFilter.Config> {

    @Autowired
    private JwtUtil jwtUtil;

    public JwtValidationFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {

            HttpServletRequest request = exchange.getRequest();
            HttpServletResponse response = exchange.getResponse();

            String authHeader = request.getHeader("Authorization");

            // Check header presence
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            String token = authHeader.substring(7);

            // Validate token
            if (!jwtUtil.validateToken(token)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            // Extract user info and add to headers
            String username = jwtUtil.extractUsername(token);
            List<String> roles = jwtUtil.extractRoles(token);

            // Mutate request to add headers for downstream services
            exchange.getRequest().mutate()
                    .header("X-User-Name", username)
                    .header("X-User-Roles", String.join(",", roles))
                    .build();

            // Check role if required by config
            if (config.getRequiredRole() != null) {
                boolean hasRole = roles.contains(config.getRequiredRole());
                if (!hasRole) {
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    return exchange.getResponse().setComplete();
                }
            }

            return chain.filter(exchange);
        };
    }

    public static class Config {
        private String requiredRole; // optional: enforce specific role per route

        public String getRequiredRole() { return requiredRole; }
        public void setRequiredRole(String requiredRole) { this.requiredRole = requiredRole; }
    }
}
 */