package com.example.BookingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookingSystem.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}


