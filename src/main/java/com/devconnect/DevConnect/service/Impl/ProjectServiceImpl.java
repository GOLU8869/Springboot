package com.devconnect.DevConnect.service.Impl;
import com.devconnect.DevConnect.dto.project.*; import com.devconnect.DevConnect.model.*; import com.devconnect.DevConnect.repository.*; import com.devconnect.DevConnect.service.ProjectService; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Service @Transactional public class ProjectServiceImpl implements ProjectService {
 private final ProjectRepository projects; private final DeveloperRepository developers; private final SkillRepository skills;
 public ProjectServiceImpl(ProjectRepository p,DeveloperRepository d,SkillRepository s){projects=p;developers=d;skills=s;}
 public List<ProjectResponseDTO> all(){return projects.findAll().stream().map(ProjectResponseDTO::from).toList();}
 public ProjectResponseDTO get(Long id){return projects.findById(id).map(ProjectResponseDTO::from).orElse(null);}
 public ProjectResponseDTO create(ProjectRequestDTO r){Project p=new Project();apply(p,r);return ProjectResponseDTO.from(projects.save(p));}
 public ProjectResponseDTO replace(Long id,ProjectRequestDTO r){Project p=projects.findById(id).orElse(null);if(p==null)return null;apply(p,r);return ProjectResponseDTO.from(projects.save(p));}
 public ProjectResponseDTO patch(Long id,Map<String,Object> v){Project p=projects.findById(id).orElse(null);if(p==null)return null;if(v.get("title")!=null)p.setTitle((String)v.get("title"));if(v.get("description")!=null)p.setDescription((String)v.get("description"));if(v.get("status")!=null)p.setStatus(ProjectStatus.valueOf(v.get("status").toString()));if(v.get("ownerId")!=null)p.setOwner(developers.findById(((Number)v.get("ownerId")).longValue()).orElseThrow());if(v.get("skillIds")!=null){List<Long> ids=((List<?>)v.get("skillIds")).stream().map(x->((Number)x).longValue()).toList();p.setSkills(skills.findAllById(ids));}return ProjectResponseDTO.from(projects.save(p));}
 public List<ProjectResponseDTO> byDeveloper(Long id){return projects.findProjectsByDeveloperId(id).stream().map(ProjectResponseDTO::from).toList();}
 public List<ProjectResponseDTO> bySkill(String skill){return projects.findProjectsBySkill(skill).stream().map(ProjectResponseDTO::from).toList();}
 private void apply(Project p,ProjectRequestDTO r){p.setTitle(r.getTitle());p.setDescription(r.getDescription());p.setStatus(r.getStatus());p.setOwner(developers.findById(r.getOwnerId()).orElseThrow());p.setSkills(r.getSkillIds()==null?List.of():skills.findAllById(r.getSkillIds()));}
}
