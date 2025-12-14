package com.example.SpringSecurityFirstApp.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping()
    public String hello(HttpServletRequest request){
        return "Hello world! "+request.getSession().getId();
    }

    @PostMapping()
    public String post(HttpServletRequest request){
        return "Hello world! "+request.getSession().getId();
    }

    @GetMapping("/csrf-token")
    public CsrfToken get(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }


}
