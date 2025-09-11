package com.example.SpringSecurity.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello()
    {
        return "Hai Hello Everyone";
    }
    @GetMapping("/")
    public String home(){
        return "Welcome To Our World";
    }
    @GetMapping("/about")
    public String AboutUS(HttpServletRequest request)
    {
        return "We Are All Ways Excellent "+request.getSession().getId();
    }
      @GetMapping("/public/demo")
    public String demo(){
        return "Public page demo code";
    }

}
