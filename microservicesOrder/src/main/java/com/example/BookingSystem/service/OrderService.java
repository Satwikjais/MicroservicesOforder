package com.example.BookingSystem.service;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.BookingSystem.dto.OrderResponse;
import com.example.BookingSystem.dto.ProductDTO;
import com.example.BookingSystem.entity.Order;
import com.example.BookingSystem.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public Order create(Order order) {
        return repository.save(order);
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order update(Long id, Order order) {
        Order existing = repository.findById(id).orElseThrow();
        existing.setCustomerName(order.getCustomerName());
        existing.setQuantity(order.getQuantity());
        existing.setProductId(order.getProductId());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // 🔥 INTER-SERVICE CALL
    public OrderResponse getById(Long id) {

        Order order = repository.findById(id).orElseThrow();

        ProductDTO product = null;
        try {
            product = restTemplate.getForObject(
                "http://localhost:8081/api/products/" + order.getProductId(),
                ProductDTO.class
            );
        } catch (Exception e) {
            product = null; // graceful handling
        }

        OrderResponse response = new OrderResponse();
        response.setOrder(order);
        response.setProduct(product);

        return response;
    }
}

