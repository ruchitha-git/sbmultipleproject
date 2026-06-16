package com.example.sbmultipleproject.Repository;

import com.example.sbmultipleproject.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface orderrepository extends JpaRepository <Orders,Long>{
}
