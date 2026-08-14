package com.resourcehub.backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ResourceDTO {
    private Long id;
    private String title;
    private String category;
    private String description;
    private String fileName;
    private String fileType;
    private Long fileSize;
    private int downloadCount;
    private LocalDateTime uploadedAt;
    private String uploaderName;
    private Long uploaderId;
}