package com.example.sbmultipleproject.Controller;

import com.example.sbmultipleproject.Entity.Orders;
import com.example.sbmultipleproject.Service.orderservice;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class ordercontroller {
    @Autowired
    private orderservice os;
    @PostMapping("/insert")
    public Orders insert(@RequestBody Orders orders)
    {
        return os.insert(orders);
    }
    @GetMapping("/fetch")
    public List<Orders>getorderdetails()
    {
        return os.getorderdetails();
    }
    @GetMapping("/fetch/{id}")
    public Orders getorderdetailsbyid(@PathVariable Long id)
    {
        return os.getorderdetailsbyid(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deletedata(@PathVariable Long id)
    {
        return os.deletedata(id);
    }
}



