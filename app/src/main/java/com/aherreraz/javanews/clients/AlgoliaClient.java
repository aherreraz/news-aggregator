package com.aherreraz.javanews.clients;

import com.aherreraz.javanews.models.dto.AlgoliaResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class AlgoliaClient {
    private final RestClient restClient;

    public AlgoliaClient(@Value("${algolia.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public AlgoliaResponse fetchJavaNews() {
        return restClient.get().uri("/search_by_date?query=\"java\"").retrieve().body(AlgoliaResponse.class);
    }
}
