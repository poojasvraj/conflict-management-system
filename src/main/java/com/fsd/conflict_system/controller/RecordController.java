package com.fsd.conflict_system.controller;

import com.fsd.conflict_system.dto.CreateRecordRequest;
import com.fsd.conflict_system.dto.RecordResponse;
import com.fsd.conflict_system.dto.UpdateRecordRequest;

import com.fsd.conflict_system.service.RecordService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
@SecurityRequirement(name = "bearerAuth")
public class RecordController {

    private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }

    // Create Record
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecordResponse create(
            @Valid @RequestBody CreateRecordRequest request,
            Authentication authentication) {

        return recordService.create(
                request,
                authentication.getName()
        );
    }

    // Get All Records
    @GetMapping
    public List<RecordResponse> findAll() {

        return recordService.findAll();
    }

    // Get Record By ID
    @GetMapping("/{id}")
    public RecordResponse findById(
            @PathVariable String id) {

        return recordService.findById(id);
    }

    // Update Record
    @PutMapping("/{id}")
    public RecordResponse update(
            @PathVariable String id,
            @Valid @RequestBody UpdateRecordRequest request,
            Authentication authentication) {

        return recordService.update(
                id,
                request,
                authentication.getName()
        );
    }

    // Delete Record - ADMIN only
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    public void delete(
            @PathVariable String id) {

        recordService.delete(id);
    }
}