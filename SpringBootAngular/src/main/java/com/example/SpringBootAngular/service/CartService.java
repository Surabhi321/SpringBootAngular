package com.example.SpringBootAngular.service;

import com.example.SpringBootAngular.model.Cart;
import com.example.SpringBootAngular.repo.CartRepo;
import com.example.SpringBootAngular.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepo cartrepo;

    @Autowired
    private ProductRepo productRepo;
    public List<Cart> getAllCartProduct(){
        return cartrepo.findAll();
    }

    public Cart addToCart(Cart cart) {
        return cartrepo.save(cart);
    }

    public void deleteProductById(Integer id) {
        cartrepo.deleteById(id);
    }
}
