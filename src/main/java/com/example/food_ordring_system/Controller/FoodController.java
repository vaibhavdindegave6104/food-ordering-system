package com.example.food_ordring_system.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.food_ordring_system.Entity.Food;
import com.example.food_ordring_system.Service.FoodService;

@RestController
@RequestMapping("/Foods")
public class FoodController {
    
    @Autowired
    FoodService service;

    @GetMapping
    public List<Food> getFoodAll(){
        return service.getAllFood();
    }


    @GetMapping("/{id}")
    public Food getFoodByID(@PathVariable int id){
        return service.getFoodById(id);
    }

    @PostMapping
    public Food saveFood(@RequestBody Food food){
        return service.saveFood(food);
    }

    @PutMapping
    public Food updateFood(@RequestBody Food food){
        return service.updateFood(food);
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id){
        return service.deleteFood(id);
    }

    
}
