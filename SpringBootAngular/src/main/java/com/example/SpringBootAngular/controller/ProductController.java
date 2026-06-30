package com.example.SpringBootAngular.controller;


import com.example.SpringBootAngular.model.Product;
import com.example.SpringBootAngular.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("")
public class ProductController {
    @Autowired
    private ProductService pservice;
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(pservice.getAllProducts(), HttpStatus.OK);
    }

    @PostMapping("/products/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody Product pro){
        return new ResponseEntity<>(pservice.addProduct(pro),HttpStatus.OK);
    }

}
