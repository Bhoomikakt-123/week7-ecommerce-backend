package com.ecommerce.model.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Data
public class Payment {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@OneToOne
private Order order;
private double amount;
private String status;
}