package com.fsd.conflict_system.service;

import com.fsd.conflict_system.dto.CreateRecordRequest;
import com.fsd.conflict_system.dto.RecordResponse;
import com.fsd.conflict_system.dto.UpdateRecordRequest;

import com.fsd.conflict_system.exception.ConflictException;
import com.fsd.conflict_system.exception.ResourceNotFoundException;

import com.fsd.conflict_system.model.ConflictHistory;
import com.fsd.conflict_system.model.SharedRecord;

import com.fsd.conflict_system.repository.ConflictRepository;
import com.fsd.conflict_system.repository.RecordRepository;

import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;

import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class RecordService {

    private final RecordRepository recordRepository;

    private final ConflictRepository conflictRepository;

    private final MongoTemplate mongoTemplate;

    public RecordService(
            RecordRepository recordRepository,
            ConflictRepository conflictRepository,
            MongoTemplate mongoTemplate) {

        this.recordRepository = recordRepository;
        this.conflictRepository = conflictRepository;
        this.mongoTemplate = mongoTemplate;
    }

    // Create Record
    public RecordResponse create(
            CreateRecordRequest request,
            String userEmail) {

        SharedRecord record = new SharedRecord(
                request.title(),
                request.description(),
                request.status(),
                userEmail
        );

        SharedRecord savedRecord = recordRepository.save(record);

        return RecordResponse.from(savedRecord);
    }

    // Get All Records
    public List<RecordResponse> findAll() {

        return recordRepository.findAll()
                .stream()
                .map(RecordResponse::from)
                .toList();
    }

    // Get Record By ID
    public RecordResponse findById(String id) {

        SharedRecord record = recordRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Record not found: " + id
                        )
                );

        return RecordResponse.from(record);
    }

    // Update Record with Conflict Detection
    public RecordResponse update(
            String id,
            UpdateRecordRequest request,
            String userEmail) {

        // Match record ID and expected version
        Query query = new Query(
                Criteria.where("_id").is(id)
                        .and("version").is(request.expectedVersion())
        );

        // Prepare updated fields
        Update update = new Update()
                .set("title", request.title())
                .set("description", request.description())
                .set("status", request.status())
                .set("updatedBy", userEmail)
                .set("updatedAt", Instant.now())
                .inc("version", 1);

        // Atomic MongoDB update
        SharedRecord updated = mongoTemplate.findAndModify(
                query,
                update,
                FindAndModifyOptions.options().returnNew(true),
                SharedRecord.class
        );

        // Update successful
        if (updated != null) {
            return RecordResponse.from(updated);
        }

        // Fetch current database record
        SharedRecord current = recordRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Record not found: " + id
                        )
                );

        // Store conflict history
        ConflictHistory conflict = new ConflictHistory(
                id,
                userEmail,
                request.title(),
                request.description(),
                request.status(),
                request.expectedVersion(),
                current.getVersion(),
                "VERSION_MISMATCH: record changed after it was read"
        );

        conflictRepository.save(conflict);

        // Reject conflicting update
        throw new ConflictException(
                id,
                request.expectedVersion(),
                current.getVersion()
        );
    }

    // Delete Record
    public void delete(String id) {

        if (!recordRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Record not found: " + id
            );
        }

        recordRepository.deleteById(id);
    }
}