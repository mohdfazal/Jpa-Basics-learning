package com.example.SPRING.JPA.BASICS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository ;

    public String addUser(User user){
        userRepository.save(user);
        return "User Added";
    }
    public List<User> getAllUsers(){
       return userRepository.findAll();
    }

    public User getUserById(int id){

        return userRepository.findById(id).get();
    }

    public String deleteUserById(Integer id){
        userRepository.deleteById(id);
        return "User deleted with id " + id ;
    }

    public String deleteAllUsers(){
        userRepository.deleteAll();
        return "All User Deleted Successfully ";
    }

    public String updateUserName(Integer id, String name){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User name updated with id "+ id));
        user.setName(name);
        userRepository.save(user);
        return "User name updated with id : " + id;
    }
}
