package com.example.sbmultipleproject.Service;

import com.example.sbmultipleproject.Entity.Customer;
import com.example.sbmultipleproject.Repository.customerrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class customerservice {
    @Autowired
    customerrepository cr;
    public Customer insertdata(Customer customer){
        return cr.save(customer);
    }
    public List<Customer> getcustomerdetails()
    {
        return cr.findAll();
    }
    public Customer getcustomerdetailsbyid(Long id)
    {
        return cr.findById(id).orElse(null);
    }
    public Customer updatedata(Long id,Customer customer)
    {
        Customer r=cr.findById(id).orElse(null);
        r.setName(customer.getName());
        r.setEmail(customer.getEmail());
        r.setAddress(customer.getAddress());

        return cr.save(r);
    }

}
