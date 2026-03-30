package com.ecommerce.model.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Data
public class Product {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String name;
private double price;
private int stock;
@ManyToOne
private Category category;
}