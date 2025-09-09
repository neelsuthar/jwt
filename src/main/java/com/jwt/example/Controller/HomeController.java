package com.jwt.example.Controller;

import com.jwt.example.Model.User;
import com.jwt.example.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/home")
public class HomeController {
    @Autowired
    private UserService userService;
    @GetMapping("/user")
    public List<User> getUser() {
        System.out.println("getting user data");
        return userService.getStores();
    }
    @GetMapping("/current-user")
    public String LoggedInUser(Principal principal){
        return principal.getName();
    }
}