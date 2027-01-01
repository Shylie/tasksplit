package com.tasksplit.task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUpdateTaskDTO (
    @NotBlank
    @Size(max =255)
    String title,

    @NotNull
    String description
) {}
