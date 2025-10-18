package com.example.orchestrator.client;

import com.example.orchestrator.dto.ProductDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class CrudServiceClient {

    private final WebClient webClient;

    public CrudServiceClient(WebClient.Builder webClientBuilder,
                            @Value("${crud.service.url}") String crudServiceUrl) {
        this.webClient = webClientBuilder.baseUrl(crudServiceUrl).build();
    }

    public List<ProductDTO> getAllProducts() {
        return webClient.get()
                .uri("/api/products")
                .retrieve()
                .bodyToFlux(ProductDTO.class)
                .collectList()
                .block();
    }

    public ProductDTO getProductById(Long id) {
        return webClient.get()
                .uri("/api/products/{id}", id)
                .retrieve()
                .bodyToMono(ProductDTO.class)
                .block();
    }

    public ProductDTO createProduct(ProductDTO product) {
        return webClient.post()
                .uri("/api/products")
                .body(Mono.just(product), ProductDTO.class)
                .retrieve()
                .bodyToMono(ProductDTO.class)
                .block();
    }

    public ProductDTO updateProduct(Long id, ProductDTO product) {
        return webClient.put()
                .uri("/api/products/{id}", id)
                .body(Mono.just(product), ProductDTO.class)
                .retrieve()
                .bodyToMono(ProductDTO.class)
                .block();
    }

    public void deleteProduct(Long id) {
        webClient.delete()
                .uri("/api/products/{id}", id)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }
}

