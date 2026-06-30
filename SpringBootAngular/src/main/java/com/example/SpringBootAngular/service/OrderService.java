package com.example.SpringBootAngular.service;

import com.example.SpringBootAngular.model.Order;
import com.example.SpringBootAngular.model.Product;
import com.example.SpringBootAngular.model.dto.OrderDTO;
import com.example.SpringBootAngular.repo.OrderRepo;
import com.example.SpringBootAngular.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderrepo;

    @Autowired
    private ProductRepo productrepo;

    public OrderDTO addOrder(OrderDTO orderdto) {
        Product product = productrepo.findById(orderdto.getProductId())
                .orElseThrow(()->new RuntimeException("Product not found"));

        Order order = new Order();
        order.setProduct(product);
        order.setQuantity(orderdto.getQuantity());
        order.setTotalprice(orderdto.getQuantity() * product.getPrice());
        Order saveorder = orderrepo.save(order);
        return convertToDTO(saveorder);
    }

    private OrderDTO convertToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setProductId(order.getProduct().getId());
        dto.setProductName(order.getProduct().getName());
        dto.setQuantity(order.getQuantity());
        dto.setTotalprice(order.getTotalprice());
        return dto;
    }

    public List<Order> getAllOrders() {
        return orderrepo.findAll();
    }

    public OrderDTO getOrderById(Integer id) {
        Order order = orderrepo.findById(id).orElseThrow(()->new RuntimeException("Order not found"));
        return convertToDTO(order);
    }
}
