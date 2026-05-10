package com.example.StoreScoutApplication.config;

import com.example.StoreScoutApplication.client.StoreClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class StoreClientConfig {

    @Value("${fakestore.base-url}")
    private String baseUrl;

    @Bean
    public StoreClient storeClient(){
        RestClient restClient = RestClient.builder().baseUrl(baseUrl).build();
        return HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient))
                .build()
                .createClient(StoreClient.class);
    }
}
