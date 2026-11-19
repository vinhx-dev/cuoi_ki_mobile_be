package com.example.ecom.backend.service.recommendation.impl;

import com.example.ecom.backend.dto.product.response.ProductSummaryResponse;
import com.example.ecom.backend.service.recommendation.RecommendationClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

/**
 * Gọi GET {app.recommendation.url}?userId={id}.
 * Microservice trả về mảng JSON: [{"id":1,"name":"...","price":100000,"image":"..."}].
 */
@Slf4j
@Component
public class RecommendationClientImpl implements RecommendationClient {

    private final String url;
    private final RestClient restClient;

    public RecommendationClientImpl(@Value("${app.recommendation.url:}") String url,
                                    @Value("${app.recommendation.timeout:3s}") Duration timeout) {
        this.url = url == null ? "" : url.trim();
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(timeout);
        factory.setReadTimeout(timeout);
        this.restClient = RestClient.builder().requestFactory(factory).build();
    }

    @Override
    public Optional<List<ProductSummaryResponse>> getHomeProducts(Long userId) {
        if (url.isEmpty()) {
            return Optional.empty();
        }
        try {
            List<ProductSummaryResponse> body = restClient.get()
                    .uri(url + "?userId={userId}", userId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<ProductSummaryResponse>>() {});
            return Optional.ofNullable(body);
        } catch (Exception e) {
            log.warn("Gọi service gợi ý thất bại (userId={}): {}", userId, e.getMessage());
            return Optional.empty();
        }
    }
}
