package com.example.SpringBootAngular.controller;

import com.example.SpringBootAngular.model.Cart;
import com.example.SpringBootAngular.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class CartController {
    @Autowired
    private CartService cartservice;


    @GetMapping("/cart")
    public ResponseEntity<List<Cart>> getAllCartProduct(){
        return new ResponseEntity<>(cartservice.getAllCartProduct(), HttpStatus.OK);
    }

    @PostMapping("/cart")
    public ResponseEntity<Cart> addToCart(@RequestBody Cart cart){
        return new ResponseEntity<>(cartservice.addToCart(cart),HttpStatus.OK);
    }

    @DeleteMapping("/cart/{id}")
    public ResponseEntity<Cart> deleteProductById(@PathVariable("id") Integer id){
        cartservice.deleteProductById(id);
        return ResponseEntity.ok().build();
    }
}
