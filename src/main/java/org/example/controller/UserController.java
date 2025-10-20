package org.example.controller;

import org.example.dao.UserDAO;
import org.example.model.User;
import org.example.service.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private final UserDAO userDAO;

    public UserController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable int id) {
        return userDAO.getUserById(id);
    }

    @PostMapping
    public void saveUser(@RequestBody User user) {
        userDAO.saveUser(user);
    }

    @GetMapping("/me")
    public String getCurrentUser(Authentication authentication) {
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = customUserDetails.getUser();
        return user.toString();
    }


    //Продукмать реализацию, добавить логин
//    @GetMapping("")
//    public User updateUser(@PathVariable User user) {
//        return userDAO.updateUser(user);
//    }
}
