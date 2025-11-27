package com.ra.module3_11_27.repository;

import com.ra.module3_11_27.model.Status;
import com.ra.module3_11_27.model.Work;

import java.util.List;

public interface WorkRepository {
    List<Work> findAllPagination(int page, int size, String searchWorkName);
    Work findById(int id);
    boolean update(Work work);
    boolean delete(int id);
    boolean save(Work work);
    int countWork(String workName);
}
