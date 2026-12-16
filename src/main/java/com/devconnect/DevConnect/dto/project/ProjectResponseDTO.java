package com.devconnect.DevConnect.dto.project;
import com.devconnect.DevConnect.model.*;
import java.time.LocalDateTime;
public record ProjectResponseDTO(Long id,String title,String description,ProjectStatus status,Long ownerId,java.util.List<String> skills,LocalDateTime createdAt,LocalDateTime updatedAt) {
 public static ProjectResponseDTO from(Project p){return new ProjectResponseDTO(p.getProjectId(),p.getTitle(),p.getDescription(),p.getStatus(),p.getOwner().getDeveloperId(),p.getSkills().stream().map(Skill::getName).sorted().toList(),p.getCreatedAt(),p.getUpdatedAt());}
}
