package com.example.postsService.auth;

import org.springframework.stereotype.Component;

@Component
public class FeignClientInterceptor implements RequestInterceptor{

    @Override
    public void apply(RequestTemplate requestTemplate) {
        Long userId = AuthContextHolder.getCurrentUserId();
        if(userId != null) {
            requestTemplate.header("X-User-Id", userId.toString());
        }
    }
}


/*basically interceptor is the layer between the controller and the servlet

controller->interceptor->servlet->filter-> tomcat


Client → Interceptor 1 (Auth) → Interceptor 2 (Logging) → Target Service

Interceptor is a design pattern used to transparently intercept, inspect, or modify requests and responses before they reach their final destination.

** common use case : • Authentication & Authorization: Verifying JWT tokens, API keys, or user permissions before allowing a request into a controller.
• Logging & Auditing: Recording incoming request payloads, outgoing responses, and execution times for monitoring.
• Data Transformation: Modifying headers, compressing payloads, or formatting data (e.g., converting snake_case to camelCase).
• Rate Limiting & Caching: Blocking excessive requests from a single IP or returning cached responses early to save database load.
• Error Handling: Catching exceptions globally and formatting them into standardized error responses.
*/