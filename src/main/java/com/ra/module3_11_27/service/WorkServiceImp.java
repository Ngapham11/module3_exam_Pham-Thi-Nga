package com.ra.module3_11_27.service;

import com.ra.module3_11_27.dto.WorkDto;
import com.ra.module3_11_27.model.Status;
import com.ra.module3_11_27.model.Work;
import com.ra.module3_11_27.repository.WorkRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class WorkServiceImp implements WorkService{
    @Autowired
    private WorkRepository workRepository;
    @Autowired
    private UploadFileService uploadFileService;
    @Override
    public List<Work> findAllPagination(int page, int size, String searchWorkName) {
        return workRepository.findAllPagination(page, size, searchWorkName);
    }

    @Override
    public Work findById(int id) {
        return workRepository.findById(id);
    }

    @Override
    public boolean save(WorkDto workDto) {
        Work work = new Work();
        work.setId(workDto.getId());
        work.setWorkingName(workDto.getWorkingName());
        work.setStatus(workDto.getStatus());
        work.setDate(workDto.getDate());
        work.setDuration(workDto.getDuration());
        work.setDuration_unit(workDto.getDuration_unit());
        work.setWorkingDescription(workDto.getWorkingDescription());
        work.setWorkingProgress(workDto.getWorkingProgress());
        work.setStatus(workDto.getStatus());
        if (workDto.getWorkingImage() != null) {
            work.setWorkingImage(uploadFileService.uploadFile(workDto.getWorkingImage()));
        }
        return workRepository.save(work);
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    @Override
    public boolean update(WorkDto workDto) {
        Work work=workRepository.findById(workDto.getId());
        work.setWorkingName(workDto.getWorkingName());
        work.setStatus(workDto.getStatus());
        work.setDate(workDto.getDate());
        work.setDuration(workDto.getDuration());
        work.setDuration_unit(workDto.getDuration_unit());
        work.setWorkingDescription(workDto.getWorkingDescription());
        work.setWorkingProgress(workDto.getWorkingProgress());
        work.setStatus(workDto.getStatus());
        if (workDto.getWorkingImage() != null&&!workDto.getWorkingImage().isEmpty()) {
            work.setWorkingImage(uploadFileService.uploadFile(workDto.getWorkingImage()));
        }else {
            work.setWorkingImage(work.getWorkingImage());
        }
        return workRepository.update(work);
    }

    @Override
    public int countWork(String workName) {
        return workRepository.countWork(workName);
    }

    @Override
    public WorkDto findWorkDtoById(int id) {
        Work work=workRepository.findById(id);
        WorkDto workDto=new WorkDto();
        BeanUtils.copyProperties(work,workDto);

        return workDto;
    }
}
