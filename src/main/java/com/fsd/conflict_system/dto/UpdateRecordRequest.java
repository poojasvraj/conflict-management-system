package com.fsd.conflict_system.dto;

import com.fsd.conflict_system.enums.RecordStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateRecordRequest(

    @NotBlank
    @Size(max = 150)
    String title,

    @NotBlank
    @Size(max = 2000)
    String description,

    @NotNull
    RecordStatus status,

    @NotNull
    @Positive
    Long expectedVersion

) {
}