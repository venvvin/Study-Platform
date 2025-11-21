package com.studyplatform.study_platrform.controller;

import com.studyplatform.study_platrform.model.Task;
import com.studyplatform.study_platrform.model.TaskStatus;
import com.studyplatform.study_platrform.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/groups/{groupId}/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public List<Task> getGroupTasks(@PathVariable Long groupId) {
        return taskRepository.findByGroupId(groupId);
    }

    @PostMapping
    public Task createTask(@PathVariable Long groupId, @RequestBody Task task) {
        task.setGroupId(groupId);
        return taskRepository.save(task);
    }

    @PutMapping("/{taskId}/status")
    public Task updateTaskStatus(@PathVariable Long taskId, @RequestParam TaskStatus status) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        task.setStatus(status);
        return taskRepository.save(task);
    }
}
