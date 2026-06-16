package com.example.sbmultipleproject.Service;

import com.example.sbmultipleproject.Entity.Customer;
import com.example.sbmultipleproject.Entity.Orders;
import com.example.sbmultipleproject.Entity.Product;
import com.example.sbmultipleproject.Repository.customerrepository;
import com.example.sbmultipleproject.Repository.orderrepository;
import com.example.sbmultipleproject.Repository.productrepository;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class orderservice {
    @Autowired
    orderrepository or;
    @Autowired
    customerrepository cr;
    @Autowired
    productrepository pr;

    public Orders insert(Orders orders) {
        Customer customer = cr.findById(2L).orElse(null);
        Product product = pr.findById(2L).orElse(null);
        orders.setCustomer(customer);
        orders.setProduct(product);
        return or.save(orders);
    }

    public List<Orders> getorderdetails() {
        return or.findAll();
    }

    public Orders getorderdetailsbyid(Long id) {
        return or.findById(id).orElse(null);
    }

    public String deletedata(Long id) {
         or.deleteById(id);
         return "data deleted successfully";
    }
}
