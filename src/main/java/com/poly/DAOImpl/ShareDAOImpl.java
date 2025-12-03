package com.poly.DAOImpl;

import com.poly.dao.ShareDAO;
import com.poly.entity.Report;
import com.poly.entity.Share;
import com.poly.util.XJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class ShareDAOImpl extends GenericDAOImpl<Share, Long> implements ShareDAO {
    // --- THÊM ĐOẠN NÀY ---
    public ShareDAOImpl() {
        super(XJPA.getEntityManager(), Share.class);
    }
    public List<Report> reportShare() {
        // Sửa chữ 'model' thành 'entity' cho đúng với nơi bạn tạo class Report
        String jpql = "SELECT new com.poly.entity.Report(s.video.title, count(s), max(s.shareDate), min(s.shareDate)) " +
                "FROM Share s GROUP BY s.video.title";
        TypedQuery<Report> query = em.createQuery(jpql, Report.class);
        return query.getResultList();
    }
}
