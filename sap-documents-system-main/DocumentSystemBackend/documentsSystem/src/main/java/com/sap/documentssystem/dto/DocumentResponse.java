package com.sap.documentssystem.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class DocumentResponse {

    private UUID id;

    private String title;

    private UserDto createdBy;

    private LocalDateTime createdAt;

}