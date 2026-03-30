package com.ecommerce.model.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity @Data
public class User {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String email;
private String password;
private String name;
@OneToMany(mappedBy="user")
private List<Order> orders;
}