package com.devconnect.DevConnect.service;
import com.devconnect.DevConnect.dto.developer.*;
import java.util.*;
public interface DeveloperService {
 List<DeveloperResponseDTO> getAllDevelopers(); DeveloperResponseDTO getDeveloperByID(Long id);
 List<DeveloperResponseDTO> getDevelopersBySkill(String skill); DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO req);
 DeveloperResponseDTO replaceDeveloper(Long id,UpdateDeveloperRequestDTO req); DeveloperResponseDTO updateDeveloper(Long id,Map<String,Object> values);
}
