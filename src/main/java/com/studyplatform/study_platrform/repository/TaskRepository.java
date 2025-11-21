package com.studyplatform.study_platrform.repository;

import com.studyplatform.study_platrform.model.Task;
import com.studyplatform.study_platrform.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByGroupId(Long groupId);
    List<Task> findByGroupIdAndStatus(Long groupId, TaskStatus status);
}