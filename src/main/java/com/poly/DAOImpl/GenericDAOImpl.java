package com.poly.DAOImpl;

import com.poly.dao.GenericDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public abstract class GenericDAOImpl<T, IdType> implements GenericDAO<T, IdType> {
    // Đây là đối tượng EntityManager để thao tác với CSDL
    // Nó cần được khởi tạo (inject) khi sử dụng thực tế.
    protected EntityManager em;
    private Class<T> entityClass;

    // Constructor
    public GenericDAOImpl(EntityManager em, Class<T> entityClass) {
        this.em = em;
        this.entityClass = entityClass;
    }

    @Override
    public List<T> findAll() { // Truy vấn tất cả các thực thể [cite: 70]
        String jpql = "SELECT o FROM " + entityClass.getSimpleName() + " o";
        return em.createQuery(jpql, entityClass).getResultList();
    }

    @Override
    public T findById(IdType id) { // Truy vấn thực thể theo id [cite: 71]
        return em.find(entityClass, id);
    }

    @Override
    public void create(T entity) { // Tạo mới thực thể [cite: 72]
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.persist(entity); // Thêm thực thể vào context
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException("Lỗi khi tạo thực thể", e);
        }
    }

    @Override
    public void update(T entity) { // Cập nhật thực thể [cite: 73]
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.merge(entity); // Cập nhật thực thể
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException("Lỗi khi cập nhật thực thể", e);
        }
    }

    @Override
    public void deleteById(IdType id) { // Xóa thực thể theo id [cite: 74]
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            T entity = em.find(entityClass, id);
            if (entity != null) {
                em.remove(entity); // Xóa thực thể
            }
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException("Lỗi khi xóa thực thể", e);
        }
    }
}
