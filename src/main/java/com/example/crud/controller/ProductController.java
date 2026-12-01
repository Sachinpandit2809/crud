package com.example.crud.controller;

import com.example.crud.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.support.NullValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.crud.repository.ProductRepository;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductRepository productRepository ;

    @GetMapping("/products")
    public List<Product> getAllProduct(){
        List<Product> products = productRepository.findAll() ;
        return products;
    }

    @GetMapping("/products/{productId}")
    public Product getProduct(@PathVariable Integer productId){
        Product product = productRepository.findById(productId).get();
        return product;
    }

    @PostMapping("/product/add")
    @ResponseStatus(code = HttpStatus.CREATED)
    public Product createProduct(@RequestBody Product product){
       return  productRepository.save(product);

    }

    @PutMapping("/product/update/{productId}")
    public Product updateProduct(@PathVariable int productId ,@RequestBody Product product ){
        Product p = productRepository.findById(productId).get();
        if(product.getBrand() != null){
            p.setBrand(product.getBrand());
        }
        if(product.getColor() != null){
            p.setColor(product.getColor());
        }
        if(product.getPrice()!= null){
            p.setPrice(product.getPrice());
        }
        if(product.getStockQuantity() != null){
            p.setStockQuantity(product.getStockQuantity());
        }
        if(product.getProductName() != null){
            p.setProductName(product.getProductName());
        }
        return productRepository.save(p);
    }

    @DeleteMapping("/product/delete/{productId}") 
    public Product removeProduct(@PathVariable Integer productId){
        Product product = productRepository.findById(productId).get();
        Product bk = product;
       productRepository.delete(product);
        // return "deleted";
        return bk;
    }

}
