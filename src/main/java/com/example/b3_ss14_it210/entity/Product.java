package com.example.b3_ss14_it210.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    private Long id;

    private int stock;

    @Version
    private int version; // chống concurrency

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getVersion() { return version; }
    public void setVersion(int version) { this.version = version; }
}
