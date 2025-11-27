package com.ra.service;

import com.ra.dto.WorkingManagerDTO;
import com.ra.model.WorkingManager;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface WorkingManagerService {
    List<WorkingManager> findAll();
    boolean addWork(WorkingManagerDTO workingManagerDTO);
    WorkingManagerDTO findById(int id);
    Boolean updateWork(WorkingManagerDTO workingManagerDTO);
}
