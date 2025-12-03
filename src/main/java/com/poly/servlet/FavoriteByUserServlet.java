//package com.poly.servlet;
//
//import com.poly.DAOImpl.UserDAOImpl;
//import com.poly.dao.UserDAO;
//import com.poly.entity.Users;
//import com.poly.util.XJPA;
//import jakarta.persistence.EntityManager;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import java.io.IOException;
//
//@WebServlet("/favorite-by-user")
//public class FavoriteByUserServlet extends HttpServlet {
//    private static final String USER_ID = "teonv";
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        EntityManager em = XJPA.getEntityManager();
//        UserDAO userDAO = new UserDAOImpl(em);
//
//        try {
//            // 1. Lấy thông tin người dùng
//            Users user = userDAO.findById(USER_ID);
//
//            if (user != null) {
//                // 2. Danh sách Favorite (bao gồm video và ngày thích)
//                // Chú ý: Cần đảm bảo Lazy Loading được xử lý
//
//                request.setAttribute("user", user);
//                request.setAttribute("favorites", user.getFavorites()); // Lấy danh sách favorites
//
//                request.getRequestDispatcher("/views/favorite-by-user.jsp").forward(request, response);
//            } else {
//                response.getWriter().println("Không tìm thấy người dùng với ID: " + USER_ID);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.getWriter().println("Lỗi truy xuất dữ liệu: " + e.getMessage());
//        } finally {
//            em.close();
//        }
//    }
//}
