package com.duoc.product_service.service;

import com.duoc.product_service.dto.ProductResponse;
import com.duoc.product_service.entity.ProductEntity;
import com.duoc.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getAllProducts(){

        List<ProductEntity> entities = productRepository.findAll();
        List<ProductResponse> responses = new ArrayList<>();

        for(ProductEntity entity : entities){
            ProductResponse response = new ProductResponse(
                    entity.getId(),
                    entity.getName(),
                    entity.getPrice()
            );
            responses.add(response);
        }
        return responses;
    }

    public ProductResponse getProductById(Long id){
        Optional<ProductEntity> optionalProduct = productRepository.findById(id);

        if(optionalProduct.isPresent()){
            ProductEntity entity = optionalProduct.get();
            return new ProductResponse (
                    entity.getId(),
                    entity.getName(),
                    entity.getPrice()
            );
        }
        return null;
    }

    // createProduct
    // update
    //delete

}
