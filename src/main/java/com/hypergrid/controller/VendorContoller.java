package com.hypergrid.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vendor")
public class VendorContoller {
    @GetMapping("/dashboard")
    public String vendorDashboard() {
        return "Welcome Vendor!";
    }
}