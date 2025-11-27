package edu.icet.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity

public  class Product {
    @Id
    private Long ProductID;
    private String Name;
    private double Price;
    private String Description;
    private int Quantity;
}
