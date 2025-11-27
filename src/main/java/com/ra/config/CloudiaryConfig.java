package com.ra.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudiaryConfig {
    private static final String CLOUD_NAME = "dkodomuai";
    private static final String API_KEY = "693255659313949";
    private static final String API_SECRET = "WyltBifdpeNibtUMDZU6KizXyIY";

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap("cloud_name", CLOUD_NAME,
                "api_key", API_KEY,
                "api_secret", API_SECRET));
    }
}
