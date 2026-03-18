package com.duoc.order_service.service;

import com.duoc.order_service.dto.ProductResponse;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Service
public class ProductClient {

    private final RestClient productRestClient;

    public ProductClient(RestClient productRestClient) {
        this.productRestClient = productRestClient;
    }

    public ProductResponse getProductById(Long productId){
        try{

            return productRestClient
                    .get()
                    .uri("/products/{id}", productId)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (request,response)->{
                        throw new IllegalArgumentException("No se encontro el producto con id " + productId);
                    })
                    .body(ProductResponse.class);

        }catch (RestClientResponseException ex){
            return null;
        }
    }
}
