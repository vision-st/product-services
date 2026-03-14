package com.duoc.product_service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max=120, message = "El nombre no puede superar los 120 caracteres")
    private String name;

    @NotBlank(message = "El precio es obligatorio")
    @DecimalMin(value="0.01", message = "El precio debe ser mayor a 0")
    private Double price;

}
