package com.example.studentlist.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "bearerAuth")
public class HomeController {
    @GetMapping("/home")
    public String Home(){
        return "welcome api!";
    }
    @GetMapping("/check")
    public String getMethodName(@RequestParam String param) {
        return new String(param);
    }
}
