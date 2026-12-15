package com.fsd.conflict_system.dto;

import com.fsd.conflict_system.enums.RecordStatus;
import com.fsd.conflict_system.model.SharedRecord;

import java.time.Instant;

public record RecordResponse(

    String id,

    String title,

    String description,

    RecordStatus status,

    Long version,

    String createdBy,

    String updatedBy,

    Instant createdAt,

    Instant updatedAt

) {

    public static RecordResponse from(SharedRecord record) {

        return new RecordResponse(
            record.getId(),
            record.getTitle(),
            record.getDescription(),
            record.getStatus(),
            record.getVersion(),
            record.getCreatedBy(),
            record.getUpdatedBy(),
            record.getCreatedAt(),
            record.getUpdatedAt()
        );
    }
}