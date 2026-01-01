package com.cats.cat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ImgFolderConfig implements WebMvcConfigurer {
    // Add a Route to a Folder that is NOT in the Static Resources so that
    // Uploaded Images can be served without Reloading
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/cats/**")
            .addResourceLocations("file:uploads/cats/");
    }
}