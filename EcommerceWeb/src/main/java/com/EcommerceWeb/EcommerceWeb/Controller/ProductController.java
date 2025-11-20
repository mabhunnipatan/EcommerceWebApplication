package com.EcommerceWeb.EcommerceWeb.Controller;

import com.EcommerceWeb.EcommerceWeb.Exception.ResourceNotFoundException;
import com.EcommerceWeb.EcommerceWeb.Model.Product;
import com.EcommerceWeb.EcommerceWeb.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService productService;

    ProductController(ProductService productService){
        this.productService=productService;
    }

    @GetMapping
    public List<Product> getAll(){
        return productService.getAllProducts();
    }

    @GetMapping("/ProductById/{id}")
    public Product getById(@PathVariable Long id) throws ResourceNotFoundException {
        Product product=productService.getProductById(id);
        return product;
    }

    @PostMapping("/saveProduct")
    public Product saveProduct(@RequestBody Product product){
        return productService.saveProduct(product);
    }

    @PutMapping("/UpdateById/{id}")
    public ResponseEntity<Product> updateByIdIn(@PathVariable Long id,@RequestBody Product product1) throws ResourceNotFoundException {
        Product product= productService.updateById(id,product1).getBody();
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Long id) throws ResourceNotFoundException {
        productService.delete(id);
    }
}
