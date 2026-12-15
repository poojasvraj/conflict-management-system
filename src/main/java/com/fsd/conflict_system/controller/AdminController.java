package com.fsd.conflict_system.controller;

import com.fsd.conflict_system.dto.RecordResponse;

import com.fsd.conflict_system.model.ConflictHistory;

import com.fsd.conflict_system.service.ConflictService;
import com.fsd.conflict_system.service.RecordService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final ConflictService conflictService;

    private final RecordService recordService;

    public AdminController(
            ConflictService conflictService,
            RecordService recordService) {

        this.conflictService = conflictService;
        this.recordService = recordService;
    }

    // Get All Conflicts
    @GetMapping("/conflicts")
    public List<ConflictHistory> allConflicts() {

        return conflictService.findAll();
    }

    // Get Conflict By ID
    @GetMapping("/conflicts/{id}")
    public ConflictHistory conflictById(
            @PathVariable String id) {

        return conflictService.findById(id);
    }

    // Get All Records - ADMIN
    @GetMapping("/records")
    public List<RecordResponse> allRecords() {

        return recordService.findAll();
    }
}