package com.msrtechnologiesbd.ReUnionHub.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */

@Component
@ConfigurationProperties(prefix = "sslcommerz")
@Data
public class SSLCommerzConfig {
    private String storeId;
    private String storePassword;
    private String initUrl;
    private String successUrl;
    private String failUrl;
    private String cancelUrl;
}



