package com.shop.backend.entity;


import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable     // Marks this class so it can be embedded inside Product
public class Rating {

    private Double rate;
    private Integer count;
}