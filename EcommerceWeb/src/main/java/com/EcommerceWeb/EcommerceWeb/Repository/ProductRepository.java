package com.EcommerceWeb.EcommerceWeb.Repository;

import com.EcommerceWeb.EcommerceWeb.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long>{

}
