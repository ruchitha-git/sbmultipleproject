package com.example.sbmultipleproject.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Orders {
    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE)
    private Long oid;
    private Integer quantity;
    @ManyToOne
    private Customer customer;
    @ManyToOne
    private Product product;
}
