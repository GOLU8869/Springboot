package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.project.*; import com.devconnect.DevConnect.service.ProjectService; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/v1/projects") public class ProjectController {
 private final ProjectService service; public ProjectController(ProjectService s){service=s;}
 @GetMapping public List<ProjectResponseDTO> all(){return service.all();}
 @GetMapping("/{id}") public ResponseEntity<ProjectResponseDTO> get(@PathVariable Long id){var p=service.get(id);return p==null?ResponseEntity.notFound().build():ResponseEntity.ok(p);}
 @GetMapping("/by-developer/{developerId}") public List<ProjectResponseDTO> byDeveloper(@PathVariable Long developerId){return service.byDeveloper(developerId);}
 @PostMapping public ResponseEntity<ProjectResponseDTO> create(@RequestBody ProjectRequestDTO r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @PutMapping("/{id}") public ResponseEntity<ProjectResponseDTO> put(@PathVariable Long id,@RequestBody ProjectRequestDTO r){var p=service.replace(id,r);return p==null?ResponseEntity.notFound().build():ResponseEntity.ok(p);}
 @PatchMapping("/{id}") public ResponseEntity<ProjectResponseDTO> patch(@PathVariable Long id,@RequestBody Map<String,Object> v){var p=service.patch(id,v);return p==null?ResponseEntity.notFound().build():ResponseEntity.ok(p);}
 @GetMapping("/search") public List<ProjectResponseDTO> search(@RequestParam String skill){return service.bySkill(skill);}
}
