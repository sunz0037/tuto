package com.example.szc1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 全局CORS跨域配置
 * 允许微信小程序访问所有API接口
 * 
 * 注意：当allowCredentials为true时，不能使用allowedOrigins("*")，
 * 必须使用allowedOriginPatterns("*")或者明确指定来源
 */
@Configuration
public class CorsConfig {
    
    /**
     * CORS过滤器配置
     * 使用CorsFilter而不是WebMvcConfigurer，避免配置冲突
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        
        // 使用allowedOriginPatterns支持通配符，并且可以与allowCredentials(true)一起使用
        config.addAllowedOriginPattern("*");
        
        // 允许所有HTTP方法
        config.addAllowedMethod("*");
        
        // 允许所有请求头
        config.addAllowedHeader("*");
        
        // 允许携带凭证（cookies、authorization headers等）
        config.setAllowCredentials(true);
        
        // 预检请求缓存时间（秒）
        config.setMaxAge(3600L);
        
        // 允许暴露的响应头（小程序需要读取自定义响应头时使用）
        // 常用响应头
        config.addExposedHeader("Content-Type");
        config.addExposedHeader("Content-Length");
        config.addExposedHeader("Authorization");
        config.addExposedHeader("X-Requested-With");
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有路径应用CORS配置
        source.registerCorsConfiguration("/**", config);
        
        return new CorsFilter(source);
    }
}
