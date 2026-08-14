package com.resourcehub.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Uploads folder එක static resource එකක් ලෙස serve කිරීම
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}