package com.example.sbmultipleproject.Controller;

import com.example.sbmultipleproject.Entity.Customer;
import com.example.sbmultipleproject.Entity.Product;
import com.example.sbmultipleproject.Service.customerservice;
import com.example.sbmultipleproject.Service.productservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class productcontroller {
    @Autowired
    productservice ps;
    @PostMapping("/insert")
    public Product inserdata(@RequestBody Product product){
        return ps.insertdata(product);
    }
    @GetMapping("/fetch")
    public List<Product>getproductdetails(){
        return ps.getproductdetails();
    }
    @GetMapping("fetch/{id}")
    public Product getproductdetails(@PathVariable Long id)
    {
        return ps.getproductdetailsbyid(id);
    }
}


