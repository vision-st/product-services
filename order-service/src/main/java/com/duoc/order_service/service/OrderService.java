package com.duoc.order_service.service;

import com.duoc.order_service.dto.CreateOrderRequest;
import com.duoc.order_service.dto.OrderResponse;
import com.duoc.order_service.dto.ProductResponse;
import com.duoc.order_service.util.OrderIdGenerator;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ProductClient productClient;
    private final OrderIdGenerator orderIdGenerator;

    public OrderService(ProductClient productClient, OrderIdGenerator orderIdGenerator) {
        this.productClient = productClient;
        this.orderIdGenerator = orderIdGenerator;
    }

    public OrderResponse createOrder(CreateOrderRequest request){
        ProductResponse product = productClient.getProductById(request.getProductId());

        if(product == null){
            return null;
        }

        double total = product.getPrice() * request.getQuantity();

        return new OrderResponse(
                orderIdGenerator.nextId(),
                product.getId(),
                product.getName(),
                request.getQuantity(),
                product.getPrice(),
                total
        );
    }
}
