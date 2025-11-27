package com.ra.repository.imp;

import com.ra.model.WorkingManager;
import com.ra.repository.WorkingManagerRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class WorkingManagerRepositoryImp implements WorkingManagerRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<WorkingManager> findAll() {
        return entityManager.createQuery("from WorkingManager", WorkingManager.class).getResultList();
    }

    @Override
    public boolean save(WorkingManager workingManager) {
        try {
            entityManager.persist(workingManager);
            return true;

        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public WorkingManager findById(int id) {
        return entityManager.createQuery("from WorkingManager where id = :id", WorkingManager.class)
                .setParameter("id", id).getSingleResult();
    }

    @Override
    @Transactional
    public boolean update(WorkingManager workingManager) {
        try {
            entityManager.merge(workingManager);
            return true;
        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }


}
