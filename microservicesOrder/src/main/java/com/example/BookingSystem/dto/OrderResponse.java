package com.example.BookingSystem.dto;

import com.example.BookingSystem.entity.Order;

public class OrderResponse {

    private Order order;
    private ProductDTO product;

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }
}

