package com.shop.backend.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")  // allows long descriptions
    private String description;

    private Double price;

    private String category;

    private String image;           // URL to the product image

    @Embedded                       // Rating is stored as columns in the same table
    private Rating rating;
}
