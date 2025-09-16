package com.hypergrid.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vendors")
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vendor_id")
    private Long vendorId;

    @Column(name = "business_name")
    private String businessName;

    @Column(name = "business_type")
    private String businessType;  // dealer / distributor / manufacturer

    @Column(name = "registration_number")
    private String registrationNumber; // Govt Registration / License No.

    @Column(name = "certifications")
    private String certifications; // Organic, Fair Trade, etc.

    @Column(name = "gst_number")
    private String gstNumber;

    @Column(name = "bank_details")
    private String bankDetails;

    @Column(name = "warehouse_facilities")
    private String warehouseFacilities;  // optional

    @Column(name = "delivery_tieups")
    private String deliveryTieUps;  // optional

    @OneToOne
    @JoinColumn(name = "common_id", referencedColumnName = "common_id")
    private CommonDetails commonDetails;

    @OneToOne
    @JoinColumn(name = "address_id", referencedColumnName = "address_id")
    private Address address;

    public Vendor() {
    }

    public Vendor(Long vendorId, String businessName, String businessType, String registrationNumber, String certifications, String gstNumber, String bankDetails, String warehouseFacilities, String deliveryTieUps, CommonDetails commonDetails, Address address) {
        this.vendorId = vendorId;
        this.businessName = businessName;
        this.businessType = businessType;
        this.registrationNumber = registrationNumber;
        this.certifications = certifications;
        this.gstNumber = gstNumber;
        this.bankDetails = bankDetails;
        this.warehouseFacilities = warehouseFacilities;
        this.deliveryTieUps = deliveryTieUps;
        this.commonDetails = commonDetails;
        this.address = address;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCertifications() {
        return certifications;
    }

    public void setCertifications(String certifications) {
        this.certifications = certifications;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    public String getBankDetails() {
        return bankDetails;
    }

    public void setBankDetails(String bankDetails) {
        this.bankDetails = bankDetails;
    }

    public String getWarehouseFacilities() {
        return warehouseFacilities;
    }

    public void setWarehouseFacilities(String warehouseFacilities) {
        this.warehouseFacilities = warehouseFacilities;
    }

    public String getDeliveryTieUps() {
        return deliveryTieUps;
    }

    public void setDeliveryTieUps(String deliveryTieUps) {
        this.deliveryTieUps = deliveryTieUps;
    }

    public CommonDetails getCommonDetails() {
        return commonDetails;
    }

    public void setCommonDetails(CommonDetails commonDetails) {
        this.commonDetails = commonDetails;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Vendor{" +
                "vendorId=" + vendorId +
                ", businessName='" + businessName + '\'' +
                ", businessType='" + businessType + '\'' +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", certifications='" + certifications + '\'' +
                ", gstNumber='" + gstNumber + '\'' +
                ", bankDetails='" + bankDetails + '\'' +
                ", warehouseFacilities='" + warehouseFacilities + '\'' +
                ", deliveryTieUps='" + deliveryTieUps + '\'' +
                ", commonDetails=" + commonDetails +
                ", address=" + address +
                '}';
    }
}
