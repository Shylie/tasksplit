package com.task.split.workareamember.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WorkAreaMemberDTO(
        Integer id,
        @JsonProperty("workArea_id") Integer workAreaId,
        @JsonProperty("user_ID") Integer userId,
        String role) {
}
