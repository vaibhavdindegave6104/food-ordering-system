package com.example.food_ordring_system.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.food_ordring_system.Entity.Food;
import com.example.food_ordring_system.Repository.FoodRepository;

@Service
public class FoodService {
    
    @Autowired
    FoodRepository repo;

    public List<Food> getAllFood(){
        return repo.findAll();
    }

    public Food getFoodById(@PathVariable int id){
        return repo.findById(id).orElse(null);
    }

    public Food saveFood(Food food){
        return repo.save(food);
    }

    public Food updateFood(Food  food){
        return repo.save(food);
    }

    public String deleteFood(int id){
        repo.deleteById(id);
        return "Food Deleted Successfully";
    }
}
