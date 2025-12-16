package com.web.dev.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ProductDetail {
    @Id
    private Long id;

    private String description;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Product product;
}