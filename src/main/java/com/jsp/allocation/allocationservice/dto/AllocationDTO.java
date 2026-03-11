package com.jsp.allocation.allocationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigInteger;
import java.time.Year;
import java.util.Date;
@Data
@AllArgsConstructor
public class AllocationDTO {
    private BigInteger empId;
    private BigInteger grantId;
    private BigInteger grantNumber;
    private Date grantDate;
    private long frequency;
    private String Status;
    private Date createdDate;
    private Date modifiedDate;

}
