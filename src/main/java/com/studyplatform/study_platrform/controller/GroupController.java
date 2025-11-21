package com.studyplatform.study_platrform.controller;

import com.studyplatform.study_platrform.model.Group;
import com.studyplatform.study_platrform.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/groups")
public class GroupController {
    
    @Autowired
    private GroupRepository groupRepository;
    
    @GetMapping
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }
    
    @PostMapping
    public Group createGroup(@RequestBody Group group) {
        // Устанавливаем значения по умолчанию для обязательных полей, если не переданы
        if (group.getCreatedAt() == null) {
            group.setCreatedAt(LocalDateTime.now());
        }
        if (group.getCreatedBy() == null || group.getCreatedBy().isBlank()) {
            group.setCreatedBy("system");
        }
        return groupRepository.save(group);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Group> getGroupById(@PathVariable Long id) {
        return groupRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupById(@PathVariable Long id) {
        if (!groupRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        groupRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
