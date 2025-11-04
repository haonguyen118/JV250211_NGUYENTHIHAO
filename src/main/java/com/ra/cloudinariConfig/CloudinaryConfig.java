package com.ra.cloudinariConfig;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name","haonguyen118",
                "api_key","695182862549515",
                "api_secret","MAkeaMT66sIqQxLNBKLN4wmss8U"
        ));
    }
}
