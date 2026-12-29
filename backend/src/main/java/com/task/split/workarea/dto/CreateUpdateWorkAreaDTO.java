package com.task.split.workarea.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateUpdateWorkAreaDTO (
    @NotBlank
    @Size(max =255)
    String name,

    @NotNull
    @JsonProperty("created_by") Integer createdBy
) {}
