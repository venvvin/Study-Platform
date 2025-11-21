package com.studyplatform.study_platrform.repository;

import com.studyplatform.study_platrform.model.Resource;
import com.studyplatform.study_platrform.model.ResourceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    List<Resource> findByGroupId(Long groupId);

    List<Resource> findByGroupIdAndType(Long groupId, ResourceType type);
}