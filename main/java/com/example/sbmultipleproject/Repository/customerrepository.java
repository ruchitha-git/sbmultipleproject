package com.example.sbmultipleproject.Repository;

import com.example.sbmultipleproject.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface customerrepository extends JpaRepository<Customer,Long> {

}
