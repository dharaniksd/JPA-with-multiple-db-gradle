package com.ksd.JPA_with_multiple_db_gradle.controller;

import com.ksd.JPA_with_multiple_db_gradle.mysql.entity.User;
import com.ksd.JPA_with_multiple_db_gradle.mysql.repo.UserRepo;
import com.ksd.JPA_with_multiple_db_gradle.oracle.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HomeController {

    @Autowired
    UserRepo userRepo;

    @Autowired
    ProductRepo productRepo;

    @RequestMapping("/users")
    public Object getUser(){
        return userRepo.findAll();
    }

    @RequestMapping("/products")
    public Object getProduct(){
        return productRepo.findAll();
    }

}
