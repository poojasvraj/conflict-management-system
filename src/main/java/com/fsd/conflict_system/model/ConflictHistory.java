package com.fsd.conflict_system.model;

import com.fsd.conflict_system.enums.RecordStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "conflicts")
public class ConflictHistory {

    @Id
    private String id;

    private String recordId;

    private String attemptedBy;

    private String attemptedTitle;

    private String attemptedDescription;

    private RecordStatus attemptedStatus;

    private Long expectedVersion;

    private Long actualVersion;

    private String reason;

    private Instant createdAt;

    public ConflictHistory() {
    }

    public ConflictHistory(String recordId, String attemptedBy,
                           String attemptedTitle,
                           String attemptedDescription,
                           RecordStatus attemptedStatus,
                           Long expectedVersion,
                           Long actualVersion,
                           String reason) {

        this.recordId = recordId;
        this.attemptedBy = attemptedBy;
        this.attemptedTitle = attemptedTitle;
        this.attemptedDescription = attemptedDescription;
        this.attemptedStatus = attemptedStatus;
        this.expectedVersion = expectedVersion;
        this.actualVersion = actualVersion;
        this.reason = reason;
        this.createdAt = Instant.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getAttemptedBy() {
        return attemptedBy;
    }

    public void setAttemptedBy(String attemptedBy) {
        this.attemptedBy = attemptedBy;
    }

    public String getAttemptedTitle() {
        return attemptedTitle;
    }

    public void setAttemptedTitle(String attemptedTitle) {
        this.attemptedTitle = attemptedTitle;
    }

    public String getAttemptedDescription() {
        return attemptedDescription;
    }

    public void setAttemptedDescription(String attemptedDescription) {
        this.attemptedDescription = attemptedDescription;
    }

    public RecordStatus getAttemptedStatus() {
        return attemptedStatus;
    }

    public void setAttemptedStatus(RecordStatus attemptedStatus) {
        this.attemptedStatus = attemptedStatus;
    }

    public Long getExpectedVersion() {
        return expectedVersion;
    }

    public void setExpectedVersion(Long expectedVersion) {
        this.expectedVersion = expectedVersion;
    }

    public Long getActualVersion() {
        return actualVersion;
    }

    public void setActualVersion(Long actualVersion) {
        this.actualVersion = actualVersion;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}