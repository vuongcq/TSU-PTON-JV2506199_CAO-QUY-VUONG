package com.ra.service.imp;

import com.ra.dto.WorkingManagerDTO;
import com.ra.model.WorkingManager;
import com.ra.repository.WorkingManagerRepository;
import com.ra.repository.imp.WorkingManagerRepositoryImp;
import com.ra.service.UploadFileService;
import com.ra.service.WorkingManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WorkingManagerServiceImp implements WorkingManagerService {

    @Autowired
    private WorkingManagerRepository workingManagerRepository;

    @Autowired
    private UploadFileService uploadFileService;

    @Override
    public List<WorkingManager> findAll() {
        return workingManagerRepository.findAll();
    }

    @Override
    @Transactional
    public boolean addWork(WorkingManagerDTO workingManagerDTO) {
        try {
            WorkingManager workingManager = new WorkingManager();

            workingManager.setWorkingName(workingManagerDTO.getWorkingName());
            workingManager.setPersonName(workingManagerDTO.getPersonName());
            workingManager.setStartDate(workingManagerDTO.getStartDate());
            workingManager.setDuration(workingManagerDTO.getDuration());
            workingManager.setDurationUnit(workingManagerDTO.getDurationUnit());
            workingManager.setWorkingDescription(workingManagerDTO.getWorkingDescription());
            workingManager.setWorkingProgress(workingManagerDTO.getWorkingProgress());
            workingManager.setStatus(workingManagerDTO.getStatus());

            if (workingManagerDTO.getWorkingImageFile() !=null && workingManagerDTO.getWorkingImageFile().isEmpty()){
                String url = uploadFileService.uploadFile(workingManagerDTO.getWorkingImageFile());
                workingManager.setWorkingImages(url);
            }

            return workingManagerRepository.save(workingManager);

        } catch (Exception e){
            return false;
        }
    }

    @Override
    public WorkingManagerDTO findById(int id) {
        WorkingManager workingManager = workingManagerRepository.findById(id);
        if (workingManager == null) return null;

        WorkingManagerDTO workingManagerDTO = new WorkingManagerDTO();

        workingManagerDTO.setManageId(workingManager.getManageId());
        workingManagerDTO.setWorkingName(workingManager.getWorkingName());
        workingManagerDTO.setPersonName(workingManager.getPersonName());
        workingManagerDTO.setStartDate(workingManager.getStartDate());
        workingManagerDTO.setDuration(workingManager.getDuration());
        workingManagerDTO.setDurationUnit(workingManager.getDurationUnit());
        workingManagerDTO.setWorkingDescription(workingManager.getWorkingDescription());
        workingManagerDTO.setWorkingProgress(workingManager.getWorkingProgress());
        workingManagerDTO.setStatus(workingManager.getStatus());

        workingManagerDTO.setExistingImageUrl(workingManager.getWorkingImages());
        return workingManagerDTO;
    }

    @Override
    @Transactional
    public Boolean updateWork(WorkingManagerDTO workingManagerDTO) {
        try {
            WorkingManager workingManager = workingManagerRepository.findById((workingManagerDTO.getManageId()));
            if ((workingManager == null)) return false;

            workingManager.setWorkingName(workingManagerDTO.getWorkingName());
            workingManager.setPersonName(workingManagerDTO.getPersonName());
            workingManager.setStartDate(workingManagerDTO.getStartDate());
            workingManager.setDuration(workingManagerDTO.getDuration());
            workingManager.setDurationUnit(workingManagerDTO.getDurationUnit());
            workingManager.setWorkingDescription(workingManagerDTO.getWorkingDescription());
            workingManager.setWorkingProgress(workingManagerDTO.getWorkingProgress());
            workingManager.setStatus(workingManagerDTO.getStatus());

            if (workingManagerDTO.getWorkingImageFile()!=null && !workingManagerDTO.getWorkingImageFile().isEmpty()){
                String newUrl = uploadFileService.uploadFile(workingManagerDTO.getWorkingImageFile());
                workingManager.setWorkingImages(newUrl);
            } else {
                workingManager.setWorkingImages(workingManagerDTO.getExistingImageUrl());
            }
            return workingManagerRepository.update(workingManager);

        }catch (Exception e){
            return false;
        }
    }
}
