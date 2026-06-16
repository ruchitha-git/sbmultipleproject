package com.example.sbmultipleproject.Controller;

import com.example.sbmultipleproject.Entity.Customer;
import com.example.sbmultipleproject.Service.customerservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Customer")
public class customercontroller {
    @Autowired
    customerservice cs;
   @PostMapping("/insert")
    public Customer inserdata(@RequestBody Customer customer){
       return cs.insertdata(customer);
   }
   @GetMapping("/fetch")
    public List<Customer>getcustomerdetails(){
       return cs.getcustomerdetails();
   }
   @GetMapping("fetch/{id}")
    public Customer getcustomerdetails(@PathVariable Long id)
   {
       return cs.getcustomerdetailsbyid(id);
   }
   @PutMapping("update/{id}")
    public Customer updatedata(@PathVariable Long id,@RequestBody Customer customer)
   {
       return cs.updatedata(id,customer);
   }

}
