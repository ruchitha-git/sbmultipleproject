package com.example.sbmultipleproject.Service;

import com.example.sbmultipleproject.Entity.Customer;
import com.example.sbmultipleproject.Entity.Product;
import com.example.sbmultipleproject.Repository.productrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productservice {
    @Autowired
    productrepository pr;

    public Product insertdata(Product product) {
        return pr.save(product);
    }

    public List<Product> getproductdetails() {
        return pr.findAll();
    }

    public Product getproductdetailsbyid(Long id) {
        return pr.findById(id).orElse(null);
    }
}


