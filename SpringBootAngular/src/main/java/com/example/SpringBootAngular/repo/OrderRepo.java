package com.example.SpringBootAngular.repo;

import com.example.SpringBootAngular.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, Integer> {
}
