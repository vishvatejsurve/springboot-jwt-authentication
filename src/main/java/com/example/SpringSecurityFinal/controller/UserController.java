package com.example.SpringSecurityFinal.controller;

import com.example.SpringSecurityFinal.model.User;
import com.example.SpringSecurityFinal.service.JWTService;
import com.example.SpringSecurityFinal.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UserController {

    private UserService userService;

    private AuthenticationManager manager;

    private JWTService jwtService;


    @GetMapping("/welcome")
    public String welcome(){
        return "Hey , Welcome!!";
    }

    @PostMapping("/register")
    public User addUser(@RequestBody User user){
        return   userService.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user ){
        UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword());
        Authentication authenticate = manager.authenticate(authenticationToken);
        if (authenticate.isAuthenticated()){
            return jwtService.generateToken(user.getUsername());
        }else {
            return "Invalid";
        }
    }
}
