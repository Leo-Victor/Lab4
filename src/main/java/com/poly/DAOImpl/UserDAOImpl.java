package com.poly.DAOImpl;

import com.poly.dao.UserDAO;
import com.poly.entity.Users;
import com.poly.util.XJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class UserDAOImpl extends GenericDAOImpl<Users, String> implements UserDAO {

    public UserDAOImpl() {
        // Truyền cả 2: (1) Kết nối DB, (2) Loại Class muốn dùng
        super(XJPA.getEntityManager(), Users.class);
    }
    // Constructor, cần lấy EntityManager từ một nguồn nào đó (ví dụ: JPAUtil)
    @Override
    public Users findByIdOrEmail(String usernameOrEmail) {
        String jpql = "SELECT u FROM User u WHERE u.id = :key OR u.email = :key";
        TypedQuery<Users> query = em.createQuery(jpql, Users.class);
        query.setParameter("key", usernameOrEmail);

        List<Users> list = query.getResultList();
        return list.isEmpty() ? null : list.get(0);
    }
}
