package com.task.split.workarea.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WorkAreaDTO(
        Integer id,
        String name,
        @JsonProperty("created_by") Integer createdBy,
        @JsonProperty("Created_at") LocalDateTime createdAt) {
}
