package com.example.SpringBootAngular.controller;

import com.example.SpringBootAngular.model.Order;
import com.example.SpringBootAngular.model.Product;
import com.example.SpringBootAngular.model.dto.OrderDTO;
import com.example.SpringBootAngular.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {
    @Autowired
    private OrderService orderservice;

    @PostMapping("/order")
    public ResponseEntity<OrderDTO> addOrder(@RequestBody OrderDTO orderdto){
        return new ResponseEntity<>(orderservice.addOrder(orderdto), HttpStatus.OK);
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getAllOrders(){
        return new ResponseEntity<>(orderservice.getAllOrders(),HttpStatus.OK);
    }

    @GetMapping("order/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Integer id){
        return new ResponseEntity<>(orderservice.getOrderById(id),HttpStatus.OK);
    }
}
