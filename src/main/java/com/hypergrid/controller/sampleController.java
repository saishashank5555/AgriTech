package com.hypergrid.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/smaple")
public class sampleController
{
    @GetMapping("/get")
    public String get()
    {
        return "Welcome To Agri Tech";
    }
}