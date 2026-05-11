package com.example.ch37;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final RateLimiterService limiter;
    public WebConfig(RateLimiterService limiter) { this.limiter = limiter; }
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RateLimitInterceptor(limiter)).addPathPatterns("/**");
    }
}
