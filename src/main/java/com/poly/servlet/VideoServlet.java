package com.poly.servlet;

import com.poly.DAOImpl.VideoDAOImpl;
import com.poly.dao.VideoDAO;
import com.poly.entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/video/search")
public class VideoServlet extends HttpServlet {

    // Khi bấm link từ Menu -> Chạy vào đây
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        VideoDAO dao = new VideoDAOImpl();
        List<Video> list = dao.findByKeyword("");

        // --- THÊM ĐOẠN DEBUG NÀY VÀO ---
        System.out.println("---------------- KIỂM TRA DỮ LIỆU ----------------");
        if (list == null) {
            System.out.println("Lỗi: Danh sách bị NULL!");
        } else {
            System.out.println("Kết quả: Tìm thấy " + list.size() + " video trong Database.");
            if(list.size() > 0) {
                System.out.println("Video đầu tiên: " + list.get(0).getTitle());
            }
        }
        System.out.println("--------------------------------------------------");
        // Mở trang JSP lên để người dùng nhập từ khóa
        req.getRequestDispatcher("/views/video-search.jsp").forward(req, resp);
    }

    // Khi bấm nút "Tìm kiếm" -> Chạy vào đây
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String keyword = req.getParameter("keyword");

        // Gọi DAO để tìm kiếm
        // Gọi DAO tìm kiếm với từ khóa rỗng "" để lấy tất cả video
        VideoDAO dao = new VideoDAOImpl();
        List<Video> list = dao.findByKeyword("");

        // Đẩy kết quả ra màn hình
        req.setAttribute("videos", list);
        req.getRequestDispatcher("/views/video-search.jsp").forward(req, resp);
    }
}
