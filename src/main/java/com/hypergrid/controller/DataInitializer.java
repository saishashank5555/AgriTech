package com.hypergrid.controller;


import com.hypergrid.model.*;
import com.hypergrid.repository.AddressRepository;
import com.hypergrid.repository.AdminRepository;
import com.hypergrid.repository.CommonDetailsRepository;
import com.hypergrid.repository.VendorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CommonDetailsRepository commonDetailsRepository;
    private final AddressRepository addressRepository;
    private final AdminRepository adminRepository;

    private final VendorRepository vendorRepository;

    public DataInitializer(CommonDetailsRepository commonDetailsRepository,
                           AddressRepository addressRepository,
                           AdminRepository adminRepository, VendorRepository vendorRepository) {
        this.commonDetailsRepository = commonDetailsRepository;
        this.addressRepository = addressRepository;
        this.adminRepository = adminRepository;
        this.vendorRepository = vendorRepository;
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
        common.setRole(Role.ROLE_ADMIN);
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


// adding vendor details..,



        // ---------- CommonDetails -------------
        CommonDetails common1 = new CommonDetails();
        common1.setFirstName("Vendor");
        common1.setLastName("One");
        common1.setEmail("vendor@example.com");
        common1.setMobile("9876543210");
        common1.setPassword("password123");
        common1.setRole(Role.ROLE_VENDOR);
        common1.setStatus("ACTIVE");
        common1.setPreferredLanguage("EN");
        common1.setActive(true);
        common1.setCreatedAt(LocalDateTime.now());
        common1.setUpdatedAt(LocalDateTime.now());
        common1.setLastLogin(LocalDateTime.now());
        common1.setDeleted(false);

        CommonDetails savedCommon = commonDetailsRepository.save(common);

        // ---------- Address -------------
        Address address1 = new Address();
        address1.setLine1("123 Market Road");
        address1.setVillage("AgriVillage");
        address1.setDistrict("AgriDistrict");
        address1.setState("AgriState");
        address1.setPincode("500001");
        address1.setPrimary(true);
        address1.setAddressType("Business");
        address1.setLandmark("Near Warehouse");

        Address savedAddress = addressRepository.save(address);

        // ---------- Vendor -------------
        Vendor vendor = new Vendor();
        vendor.setBusinessName("Agri Mart");
        vendor.setBusinessType("Distributor");
        vendor.setRegistrationNumber("REG12345");
        vendor.setCertifications("Organic Certified");
        vendor.setGstNumber("GSTIN12345");
        vendor.setBankDetails("HDFC-XXXX1234");
        vendor.setWarehouseFacilities("Warehouse near city");
        vendor.setDeliveryTieUps("LogisticsX");

        vendor.setCommonDetails(savedCommon);
        vendor.setAddress(savedAddress);

        vendorRepository.save(vendor);

        System.out.println("✅ Default vendor created successfully");

        System.out.println("========== Vendor OutPut ==============");
        List<Vendor> all1 = vendorRepository.findAll();
        System.out.println(all1);
    }
}
