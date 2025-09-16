package com.hypergrid.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "vendors")
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vendorId;

    private String businessName;
    private String businessType;
    private String licenseNo;
    private String certifications;
    private String gstNumber;
    private String bankDetails;
    private String warehouseDetails;
    private String deliveryTieups;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean isActive;

    @OneToOne
    @JoinColumn(name = "common_id")
    private CommonDetails commonUser;
}