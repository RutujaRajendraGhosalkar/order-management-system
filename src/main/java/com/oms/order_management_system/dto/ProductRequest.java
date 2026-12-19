package com.oms.order_management_system.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Min;

public class ProductRequest {
    @NotBlank(message = "Product name is required")
    private String name;
    @Positive(message = "Price must be a positive value")
    @NotNull(message = "Price is required")
    private BigDecimal price;
    @Min(value = 0, message = "Stock must be a non-negative value")
    private int stock;

    public ProductRequest() {
    }

    public ProductRequest(String name, BigDecimal price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }       

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}
