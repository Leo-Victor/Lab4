package com.poly.servlet;

import com.poly.DAOImpl.FavoriteDAOImpl;
import com.poly.dao.FavoriteDAO;
import com.poly.entity.Favorite;
import com.poly.util.XJPA;
import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/all-favorites")
public class AllFavoriteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Giả sử JpaUtil.getEntityManager() trả về EntityManager
        EntityManager em = XJPA.getEntityManager();
        FavoriteDAO favoriteDAO = new FavoriteDAOImpl(em);

        try {
            // 1. Truy vấn tất cả các Favorites
            List<Favorite> favorites = favoriteDAO.findAll();

            // 2. Đưa dữ liệu vào request
            request.setAttribute("favorites", favorites);

            request.getRequestDispatcher("/views/all-favorites.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi truy xuất dữ liệu: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}
