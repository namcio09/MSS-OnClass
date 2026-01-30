package com.example.orchidserviceproject.controller;

import com.example.orchidserviceproject.entity.Orchid;
import com.example.orchidserviceproject.service.OrchidService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/orchids")
@CrossOrigin
@Tag(name = "Orchid", description = "Orchid Management API")
public class OrchidController {

    @Autowired
    private OrchidService orchidService;

    @Operation(summary = "Get All Orchids", description = "Retrieve a list of all orchids")
    @GetMapping
    public List<Orchid> getAllOrchid() {
        return orchidService.getAllOrchids();
    }

    @Operation(summary = "Create new Orchid", description = "Insert a new orchid into the system")
    @ApiResponse(responseCode = "201", description = "Orchid created successfully")
    @PostMapping
    public Orchid createOrchid(@RequestBody Orchid orchid) {
        return  orchidService.insertOrchid(orchid);
    }

    @Operation(summary = "Update Orchid", description = "Update an existing orchid by ID")
    @PutMapping("/{id}")
    public Orchid updateOrchid(@Parameter(description = "Orchid ID") @RequestBody Orchid orchid, @PathVariable Long id) {
        return orchidService.updateOrchid(orchid, id);
    }

    @Operation(summary = "Delete Orchid", description = "Delete an orchid by ID")
    @DeleteMapping("/{id}")
    public void deleteOrchid(@Parameter(description = "Orchid ID") @PathVariable Long id) {
        orchidService.deleteOrchid(orchidService.getOrchidById(id).orElse(null));
    }


    @GetMapping("/{id}")
    public Orchid getOrchidById(@PathVariable Long id) {
        return orchidService.getOrchidById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Orchid not found: " + id));
    }

}
