package com.example.orderserviceproject.service;

import com.example.orderserviceproject.dto.OrchidDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "orchid-service")
public interface OrchidService {
    @GetMapping("/api/orchids/{id}")
    OrchidDTO getOrchid(@PathVariable("id") Long id);
}
