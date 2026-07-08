package com.example.food_ordring_system.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="USER")

public class User {
    @Id
    @Column(name="Id")
    private int id;

    @Column(name="NAME")
    private String name;

    @Column(name="EMAIL")
    private String email;

    @Column(name="PASSWORD")
    private String password;

    @Column(name="MOBILE")
    private String mobile;

    @Column(name="ADDRESS")
    private String address;

    public User() {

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

    public void setEmail(String email){
        this.email=email;
    }

    public String getEmail(){
        return email;
    }

    public void setPassword(String password){
        this.password=password;
    }

    public String getPassword(){
        return password;
    }
    
    public void setMobile(String mobile){
        this.mobile=mobile;
    }

    public String getMobile(){
        return mobile;
    }

    public void setAddress(String address){
        this.address=address;

    }

    public String getAddress(){
        return address;

    }

}

    
    






