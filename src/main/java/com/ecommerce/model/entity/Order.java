package com.ecommerce.model.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity @Data
@Table(name="orders")
public class Order {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@ManyToOne
private User user;
@OneToMany(mappedBy="order", cascade=CascadeType.ALL)
private List<OrderItem> items;
private double total;
}