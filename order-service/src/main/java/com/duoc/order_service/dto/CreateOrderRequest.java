package com.duoc.order_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateOrderRequest {

    @NotNull(message="El productid es obligatorio")
    private Long productId;

    @NotNull(message="El quantity es obligatorio")
    @Min(value = 1, message = "La cantidad debe ser al menos de 1")
    private Integer quantity;
}
