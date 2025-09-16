package com.hypergrid.dto.registerdto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class AdminRegisterRequest {

    // -------- CommonDetails fields --------
    private String firstName;
    private String lastName;
    private String email;
    private String mobile;
    private String password;

    // -------- Address fields --------
    private String line1;
    private String village;
    private String district;
    private String state;
    private String pincode;

    // -------- Admin fields --------
    private String assignedRegion;
    private String accessLevel;
    private String permissions;
    private String department;
    private String region;
}
