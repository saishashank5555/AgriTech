package com.hypergrid.controller;


import com.hypergrid.model.Address;
import com.hypergrid.model.Admin;
import com.hypergrid.model.CommonDetails;
import com.hypergrid.repository.AddressRepository;
import com.hypergrid.repository.AdminRepository;
import com.hypergrid.repository.CommonDetailsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CommonDetailsRepository commonDetailsRepository;
    private final AddressRepository addressRepository;
    private final AdminRepository adminRepository;

    public DataInitializer(CommonDetailsRepository commonDetailsRepository,
                           AddressRepository addressRepository,
                           AdminRepository adminRepository) {
        this.commonDetailsRepository = commonDetailsRepository;
        this.addressRepository = addressRepository;
        this.adminRepository = adminRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create CommonDetails
        CommonDetails common = new CommonDetails();
        common.setFirstName("super");
        common.setLastName("Admin");
        common.setEmail("admin@hypergrid.com");
        common.setMobile("9999999999");
        common.setPassword("admin@123");   // In real projects use BCrypt encoder
        common.setStatus("ACTIVE");
        common.setPreferredLanguage("EN");
        common.setActive(true);
        common.setCreatedAt(LocalDateTime.now());
        common.setUpdatedAt(LocalDateTime.now());
        common.setLastLogin(LocalDateTime.now());
        common.setDeleted(false);
        common.setRole("ROLE_ADMIN");
        commonDetailsRepository.save(common);

        // Create Address
        Address address = new Address();
        address.setLine1("123 Admin Street");
        address.setVillage("Central");
        address.setDistrict("Metro");
        address.setState("Karnataka");
        address.setPincode("560001");
        address.setPrimary(true);
        address.setAddressType("Office");
        address.setLandmark("HQ Tower");
        addressRepository.save(address);

        // Create Admin
        Admin admin = new Admin();
        admin.setAssignedRegion("South Zone");
        admin.setAccessLevel("HIGH");
        admin.setPermissions("ALL");
        admin.setDepartment("Management");
        admin.setRegion("Bangalore");
        admin.setStatus("ACTIVE");
        admin.setCommonDetails(common);
        admin.setAddress(address);
        adminRepository.save(admin);

        System.out.println("✅ Default admin created successfully");


        System.out.println("========== OUTPUT ================");
        List<Admin> all = adminRepository.findAll();

        System.out.println(all.toString());


    }
}
