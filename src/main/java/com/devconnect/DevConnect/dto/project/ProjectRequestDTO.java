package com.devconnect.DevConnect.dto.project;
import com.devconnect.DevConnect.model.ProjectStatus;
public class ProjectRequestDTO {
 private String title, description; private ProjectStatus status; private Long ownerId; private java.util.List<Long> skillIds;
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public ProjectStatus getStatus(){return status;} public void setStatus(ProjectStatus v){status=v;}
 public Long getOwnerId(){return ownerId;} public void setOwnerId(Long v){ownerId=v;}
 public java.util.List<Long> getSkillIds(){return skillIds;} public void setSkillIds(java.util.List<Long> v){skillIds=v;}
}
