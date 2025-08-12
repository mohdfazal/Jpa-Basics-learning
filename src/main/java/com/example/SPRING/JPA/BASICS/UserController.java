package com.example.SPRING.JPA.BASICS;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    UserService userService ;
    @PostMapping("/add")
    public String addUser(@RequestBody User user){
        return userService.addUser(user);
    }

    @GetMapping("/getUsers")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/getUserById")
    public User getUserById(@RequestParam("id") Integer id){
        return userService.getUserById(id);
    }

    @DeleteMapping("/deleteUserById")
    public String deleteUserById(@RequestParam("id") Integer id){
        return userService.deleteUserById(id);
    }

    @DeleteMapping("/deleteAllUsers")
    public String deleteAllUsers(){
        return userService.deleteAllUsers();
    }

    @PutMapping("/updateUserNameById")
    public String updateUserName(@RequestParam int id, @RequestParam String name){
        return userService.updateUserName(id, name);
    }

}
