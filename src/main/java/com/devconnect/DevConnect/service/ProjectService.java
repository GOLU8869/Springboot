package com.devconnect.DevConnect.service;
import com.devconnect.DevConnect.dto.project.*; import java.util.*;
public interface ProjectService { List<ProjectResponseDTO> all(); ProjectResponseDTO get(Long id); ProjectResponseDTO create(ProjectRequestDTO req); ProjectResponseDTO replace(Long id,ProjectRequestDTO req); ProjectResponseDTO patch(Long id,Map<String,Object> values); List<ProjectResponseDTO> byDeveloper(Long id); List<ProjectResponseDTO> bySkill(String skill); }
