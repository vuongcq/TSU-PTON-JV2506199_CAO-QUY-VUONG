package com.ra.repository;

import com.ra.model.WorkingManager;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkingManagerRepository {
    List<WorkingManager> findAll();
    boolean save(WorkingManager workingManager);
    WorkingManager findById(int id);
    boolean update(WorkingManager workingManager);
}
