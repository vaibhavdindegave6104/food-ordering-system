package com.example.food_ordring_system.Entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Food")
public class Food {
    
    @Id

    @Column(name="ID")
    private int id;

    @Column(name="FOOD_NAME")
    private String name;

    @Column(name="PRICE")
    private Double price;

    @Column(name="CATEGORY")
    private String category;


    public Food(){

    }

    public void setId(int id){
        this.id=id;
    }

    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }

    public void setPrice(Double price){
        this.price=price;
    }

    public Double getPrice(){
        return price;
    }

    
    public void setCategory(String category){
        this.category=category;
    }

    public String getCategory(){
        return category;
    }
}

