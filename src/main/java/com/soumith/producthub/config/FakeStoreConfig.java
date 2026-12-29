package com.soumith.producthub.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class FakeStoreConfig {
    @Bean
    RestClient fakeStoreRestClient(RestClient.Builder builder,
                                   @Value("${fakestore.base-url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }
}
