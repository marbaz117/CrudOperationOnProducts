package com.group1.project1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.group1.project1.model.Product;
import com.group1.project1.service.productService;


@RestController
public class productController {
    @Autowired
    private productService productObj;
    @GetMapping("/allProducts")
    public List<Product> getAllProducts() {
        return productObj.AllProducts();
    }

    @GetMapping("/product/{prodId}")
    public Product findProdById(@PathVariable int prodId){
        return productObj.findProduct(prodId);
    }

    @PostMapping("/addProduct")
    public void addProduct(@RequestBody Product product){
        productObj.addProduct(product);
    }

    @PutMapping("/updateProduct/{prodId}")
    public void updateProduct(@PathVariable int prodId){
        
    }
    
}
