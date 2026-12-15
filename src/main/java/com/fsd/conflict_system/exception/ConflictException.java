package com.fsd.conflict_system.exception;

public class ConflictException extends RuntimeException {

    private final String recordId;

    private final Long expectedVersion;

    private final Long actualVersion;

    public ConflictException(
            String recordId,
            Long expectedVersion,
            Long actualVersion) {

        super("The record was modified by another user. Fetch the latest version and retry.");

        this.recordId = recordId;
        this.expectedVersion = expectedVersion;
        this.actualVersion = actualVersion;
    }

    public String getRecordId() {
        return recordId;
    }

    public Long getExpectedVersion() {
        return expectedVersion;
    }

    public Long getActualVersion() {
        return actualVersion;
    }
}