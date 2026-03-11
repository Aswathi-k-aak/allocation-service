package com.jsp.allocation.allocationservice.repository;

import com.jsp.allocation.allocationservice.entity.AllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface AllocationRepository extends JpaRepository<AllocationEntity, BigInteger> {


}
