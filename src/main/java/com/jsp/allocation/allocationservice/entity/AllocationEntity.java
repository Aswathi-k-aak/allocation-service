package com.jsp.allocation.allocationservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name="allocation_master")
public class AllocationEntity {

    @Id
    @Column(name="alt_Key")
    private BigInteger altKey;

    @Column(name="grant_id")
    private BigInteger grantId;

    @Column(name="allocation_Number")
    private BigInteger allocationNumber;

    @Column(name="planned_AllocationDate")
    private Date plannedAllocationDate;

    @Column(name="allocation_year")
    private String allocationYear;

    @Column(name="status")
    private String Status;

    @Column(name="created_date")
    private Date createdDate;

    @Column(name="modified_date")
    private Date modifiedDate;

}
