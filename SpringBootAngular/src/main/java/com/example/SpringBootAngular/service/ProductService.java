package com.example.SpringBootAngular.service;

import com.example.SpringBootAngular.model.Product;
import com.example.SpringBootAngular.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo prepo;

    public List<Product> getAllProducts() {
        return prepo.findAll();
    }

    public Product addProduct(Product pro) {
        return prepo.save(pro);
    }

//    public Product getProductId(){
//        return prepo
//    }
}
