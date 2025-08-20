package com.ianj751.image_processing.Controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class AuthController {
    
    @PostMapping("/register")
    public String RegisterUser(@RequestBody String user, String password) {
        //TODO: process POST request
        
        return "TODO";
    }
    @PostMapping("/login")
    public String LoginUser(@RequestBody String user, String password) {
        //TODO: process POST request
        
        return "TODO";
    }
    
}
