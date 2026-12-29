package com.task.split.workareamember.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateUpdateWorkAreaMemberDTO (
    @NotNull
    @JsonProperty("workArea_id") Integer workAreaId,

    @NotNull
    @JsonProperty("user_ID") Integer userId,

    @NotBlank
    @Size(max =255)
    String role
) {}
