package com.mandy.project_data_provider.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Finnhub API 配置類
 * 負責建立 RestTemplate 實例，供其他服務呼叫 API 使用
 */
@Configuration
public class FinnhubConfig {

    /**
     * 建立 RestTemplate Bean
     * RestTemplate 是 Spring 提供的 HTTP 請求工具
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}