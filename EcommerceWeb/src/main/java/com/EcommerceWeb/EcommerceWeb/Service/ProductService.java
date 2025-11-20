package com.EcommerceWeb.EcommerceWeb.Service;

import com.EcommerceWeb.EcommerceWeb.Exception.ResourceNotFoundException;
import com.EcommerceWeb.EcommerceWeb.Model.Product;
import com.EcommerceWeb.EcommerceWeb.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;
    // Here Constructor Injection
    ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    //List Of Products
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    //Get ById
    public Product getProductById(Long id) throws ResourceNotFoundException {
        Product product=productRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("resource Not found "+id));
        return product;
    }

    //Post or insert
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

    //update
    public ResponseEntity<Product> updateById(Long id,Product product1) throws ResourceNotFoundException{
        Product product=productRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Resource  NOt Found For this id"+id));
        product.setName(product1.getName());
        product.setDescription(product1.getDescription());
        product.setPrice(product1.getPrice());
        product.setStockQuantity(product1.getStockQuantity());
        product.setImageUrl(product1.getImageUrl());
        product.setCategory(product1.getCategory());
        Product product2=productRepository.save(product);
        return ResponseEntity.ok(product2);
    }

    //delete
    public void delete(Long id) throws ResourceNotFoundException{
        Product product= productRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Resource Not Found : "+id));
        productRepository.delete(product);
    }

}
