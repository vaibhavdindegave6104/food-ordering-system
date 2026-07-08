package com.example.food_ordring_system.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.food_ordring_system.Entity.User;
import com.example.food_ordring_system.Repository.UserRepository;



@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public List<User> getAllUsers() {
        return repo.findAll();
    }

          // Get User By ID
    public User getUserById(int id){
        return repo.findById(id).orElse(null);
    }

        // save user

    public User saveUser(User user) {
        return repo.save(user);

    }

     // Update User

     public User updatUser(User user){
        return repo.save(user);
     }

     // Delete User

     public String deleteUser(int id){
        repo.deleteById(id);

        return "User deleted Sucessfully";
     }


     public User login(String email,String password){

    return repo.findByEmailAndPassword(email,password).orElse(null);

}

}