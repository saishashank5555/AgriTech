package com.hypergrid.repository;

import com.hypergrid.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface VendorRepository extends JpaRepository<Vendor,Long> {
}