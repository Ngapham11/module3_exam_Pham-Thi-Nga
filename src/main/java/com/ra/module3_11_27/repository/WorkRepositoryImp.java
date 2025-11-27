package com.ra.module3_11_27.repository;

import com.ra.module3_11_27.model.Status;
import com.ra.module3_11_27.model.Work;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
@Repository
public class WorkRepositoryImp implements WorkRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Work> findAllPagination(int page, int size, String searchWorkName) {
        String hql="from Work w where w.workingName like :searchWorkName";
        List<Work>workList=entityManager.createQuery(hql,Work.class)
                .setParameter("searchWorkName",'%'+searchWorkName+'%')
                .setFirstResult((page-1)*size)
                .setMaxResults(size).getResultList();
        return workList;
    }

    @Override
    public Work findById(int id) {
        return entityManager.find(Work.class, id);
    }
@Transactional
    @Override
    public boolean update(Work work) {
        try {
            entityManager.merge(work);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        try {
            Work work = entityManager.find(Work.class, id);
            entityManager.remove(work);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
@Transactional
    @Override
    public boolean save(Work work) {
        try {
            entityManager.persist(work);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public int countWork(String searchWorkName) {
        String hql="from Work w where w.workingName like :searchWorkName";
        int count=entityManager.createQuery(hql,Work.class)
                .setParameter("searchWorkName",'%'+searchWorkName+'%')
                .getResultList().size();
        return count;
    }
}
