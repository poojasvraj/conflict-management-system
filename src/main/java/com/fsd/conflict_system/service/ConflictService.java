package com.fsd.conflict_system.service;

import com.fsd.conflict_system.exception.ResourceNotFoundException;

import com.fsd.conflict_system.model.ConflictHistory;

import com.fsd.conflict_system.repository.ConflictRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConflictService {

    private final ConflictRepository conflictRepository;

    public ConflictService(
            ConflictRepository conflictRepository) {

        this.conflictRepository = conflictRepository;
    }

    // Get All Conflict History
    public List<ConflictHistory> findAll() {

        return conflictRepository
                .findAllByOrderByCreatedAtDesc();
    }

    // Get Conflict By ID
    public ConflictHistory findById(String id) {

        return conflictRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Conflict not found: " + id
                        )
                );
    }
}