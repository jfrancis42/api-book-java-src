package com.example.ch37;
import jakarta.servlet.http.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.HandlerInterceptor;
public class RateLimitInterceptor implements HandlerInterceptor {
    private final RateLimiterService limiter;
    public RateLimitInterceptor(RateLimiterService limiter) { this.limiter = limiter; }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String key = "ip:" + request.getRemoteAddr();
        var result = limiter.check(key);
        response.setHeader("X-RateLimit-Limit", String.valueOf(result.limit()));
        response.setHeader("X-RateLimit-Remaining", String.valueOf(result.remaining()));
        response.setHeader("X-RateLimit-Reset", String.valueOf(result.resetEpoch()));
        if (!result.allowed()) {
            response.sendError(HttpStatus.TOO_MANY_REQUESTS.value(), "Rate limit exceeded");
            return false;
        }
        return true;
    }
}
