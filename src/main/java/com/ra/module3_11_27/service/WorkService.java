package com.ra.module3_11_27.service;

import com.ra.module3_11_27.dto.WorkDto;
import com.ra.module3_11_27.model.Status;
import com.ra.module3_11_27.model.Work;

import java.util.List;

public interface WorkService {
    List<Work> findAllPagination(int page, int size, String searchWorkName);
    Work findById(int id);
    boolean update(WorkDto workDto);
    boolean delete(int id);
    boolean save(WorkDto workDto);
    int countWork(String workName);
    WorkDto findWorkDtoById(int id);
}
