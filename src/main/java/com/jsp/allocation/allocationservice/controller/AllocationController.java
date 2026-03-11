package com.jsp.allocation.allocationservice.controller;

import com.jsp.allocation.allocationservice.dto.AppResponseDTO;
import com.jsp.allocation.allocationservice.service.AllocationService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class AllocationController {
    private AllocationService allocationService;

    @RequestMapping(value = "/uploadGrants")
    public AppResponseDTO processAllocation(@RequestBody List<Map<String,Object>>dtoList){
        return allocationService.processAllocation(dtoList);
    }
}
