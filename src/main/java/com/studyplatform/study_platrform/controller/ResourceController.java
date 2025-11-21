package com.studyplatform.study_platrform.controller;

import com.studyplatform.study_platrform.model.Resource;
import com.studyplatform.study_platrform.model.ResourceType;
import com.studyplatform.study_platrform.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups/{groupId}/resources")
public class ResourceController {

    @Autowired
    private ResourceRepository resourceRepository;

    @GetMapping
    public List<Resource> getGroupResources(@PathVariable Long groupId) {
        return resourceRepository.findByGroupId(groupId);
    }

    @PostMapping
    public Resource createdResource(@PathVariable Long groupId, @RequestBody Resource resource) {
        resource.setGroupId(groupId);
        return resourceRepository.save(resource);
    }

    @GetMapping("/type/{type}")
    public List<Resource> getResourcesByType(@PathVariable Long groupId, @PathVariable ResourceType type) {
        return resourceRepository.findByGroupIdAndType(groupId, type);
    }
}
