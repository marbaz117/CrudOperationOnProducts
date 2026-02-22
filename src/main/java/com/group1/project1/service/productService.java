package com.group1.project1.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.group1.project1.model.Product;

@Service
public class productService {
    List<Product> products=new ArrayList<>(Arrays.asList(
        new Product(10,"Iphone" , 50000),
        new Product(20,"Laptop" , 90000),
        new Product(30,"Watch" , 20000)
    )   
    );
    public List<Product> AllProducts(){
        return products;
    }
    public Product findProduct(int prodId){
        return products.stream()
                .filter(product->product.getProdId()==prodId)
                .findFirst()
                .orElse(null);
    }
    public void addProduct(Product product){
        products.add(product);
    }

}
