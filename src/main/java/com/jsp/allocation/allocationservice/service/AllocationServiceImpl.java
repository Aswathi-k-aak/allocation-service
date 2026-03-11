package com.jsp.allocation.allocationservice.service;

import com.jsp.allocation.allocationservice.dto.AppResponseDTO;
import com.jsp.allocation.allocationservice.entity.AllocationEntity;
import com.jsp.allocation.allocationservice.repository.AllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class AllocationServiceImpl implements AllocationService {

    @Autowired
    private AllocationRepository allocationRepository;

    @Override
    public AppResponseDTO processAllocation(List<Map<String, Object>> allocationList) {
        try {
            List<AllocationEntity> entityList = new ArrayList<>();
            entityList = allocationList.stream()
                    .flatMap(map -> {
                        Integer frequency =
                                map.get("frequency") != null
                                        ? (Integer) map.get("frequency") : 5;
                        LocalDate date = (LocalDate) map.get("grantDate");
                        return IntStream.range(0, frequency)
                                .mapToObj(i -> {
                                    AllocationEntity entity = new AllocationEntity();
                                    entity.setStatus("PENDING");
                                    LocalDate nextDate = date.plusDays(i + 1);
                                    entity.setPlannedAllocationDate(newDate);
                                    entity.setAllocationYear(newDate.getYear());
                                    entity.setModifiedDate(null);
                                    entity.setCreatedDate(new Date());
                                    return entity;
                                });
                    }).collect(Collectors.toList());
            allocationRepository.saveAll(entityList);
            return new AppResponseDTO("200", null,"SUCCESS",entityList);
        }catch (Exception e){
            return new AppResponseDTO("500",e.getMessage(),"FAILURE",null);
        }
    }
}
