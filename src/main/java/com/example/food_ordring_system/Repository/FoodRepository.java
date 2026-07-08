package com.example.food_ordring_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.food_ordring_system.Entity.Food;


@Repository
public interface FoodRepository extends JpaRepository <Food , Integer> {

    
} 