package com.fsd.conflict_system.dto;

import java.time.Instant;

public record ConflictResponse(

    int status,

    String message,

    String recordId,

    Long expectedVersion,

    Long actualVersion,

    String resolution,

    Instant occurredAt

) {
}