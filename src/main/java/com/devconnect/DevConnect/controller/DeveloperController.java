package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/v1/developers")
public class DeveloperController {
 private final DeveloperService service;
 public DeveloperController(DeveloperService service){this.service=service;}
 @GetMapping public List<DeveloperResponseDTO> all(){return service.getAllDevelopers();}
 @GetMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> get(@PathVariable Long id){var d=service.getDeveloperByID(id);return d==null?ResponseEntity.notFound().build():ResponseEntity.ok(d);}
 @GetMapping("/search") public List<DeveloperResponseDTO> search(@RequestParam String skill){return service.getDevelopersBySkill(skill);}
 @PostMapping public ResponseEntity<DeveloperResponseDTO> create(@RequestBody CreateDeveloperRequestDTO req){var d=service.addDeveloper(req);return d==null?ResponseEntity.status(HttpStatus.CONFLICT).build():ResponseEntity.status(HttpStatus.CREATED).body(d);}
 @PutMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> replace(@PathVariable Long id,@RequestBody UpdateDeveloperRequestDTO req){var d=service.replaceDeveloper(id,req);return d==null?ResponseEntity.notFound().build():ResponseEntity.ok(d);}
 @PatchMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> patch(@PathVariable Long id,@RequestBody Map<String,Object> req){var d=service.updateDeveloper(id,req);return d==null?ResponseEntity.notFound().build():ResponseEntity.ok(d);}
}
