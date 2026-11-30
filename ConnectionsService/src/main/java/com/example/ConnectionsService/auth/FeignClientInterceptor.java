package com.example.ConnectionsService.auth;

import org.springframework.stereotype.Component;

@Component
public class FeignClientInterceptor {

    @Override
    public void apply(RequestTemplate requestTemplate) {
        Long userId = AuthContextHolder.getCurrentUserId();
        if(userId != null) {
            requestTemplate.header("X-User-Id", userId.toString());
        }
    }
}
