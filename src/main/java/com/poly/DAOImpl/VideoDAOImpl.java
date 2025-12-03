package com.poly.DAOImpl;

import com.poly.dao.VideoDAO;
import com.poly.entity.Video;
import com.poly.util.XJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class VideoDAOImpl extends GenericDAOImpl<Video, String> implements VideoDAO {


    public VideoDAOImpl() {
        // Tự nạp EntityManager và Class vào luôn, Servlet không cần lo nữa
        super(XJPA.getEntityManager(), Video.class);
    }

    // 1. Tìm video theo từ khóa (Cho Bài 3)
    @Override
    public List<Video> findByKeyword(String keyword) {
        String jpql = "SELECT v FROM Video v WHERE v.title LIKE :kw";
        TypedQuery<Video> query = em.createQuery(jpql, Video.class);
        query.setParameter("kw", "%" + keyword + "%");

        List<Video> list = query.getResultList();

        // --- ĐOẠN DEBUG (In ra console) ---
        System.out.println("---------------- DEBUG ----------------");
        System.out.println("Từ khóa tìm kiếm: " + keyword);
        System.out.println("Số lượng tìm thấy: " + list.size());
        if (list.size() > 0) {
            System.out.println("Tên video đầu tiên: " + list.get(0).getTitle());
        } else {
            System.out.println("Không tìm thấy video nào trong DB!");
        }
        System.out.println("---------------------------------------");

        return list;
    }

    @Override
    public List<Video> findTop10BestVideos() {
        String jpql = "SELECT f.video FROM Favorite f GROUP BY f.video ORDER BY count(f) DESC";
        TypedQuery<Video> query = em.createQuery(jpql, Video.class);
        query.setMaxResults(10);
        return query.getResultList();
    }

    @Override
    public List<Video> findVideoNotLiked() {
        String jpql = "SELECT v FROM Video v WHERE v.favorites IS EMPTY";
        TypedQuery<Video> query = em.createQuery(jpql, Video.class);
        return query.getResultList();
    }
}
