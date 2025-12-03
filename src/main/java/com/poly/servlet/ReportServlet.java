package com.poly.servlet;

import com.poly.DAOImpl.ShareDAOImpl;
import com.poly.dao.ShareDAO;
import com.poly.entity.Report;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/report/share")
public class ReportServlet extends HttpServlet {

    // Bấm link phát là hiện bảng báo cáo luôn -> Chạy vào doGet
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Gọi DAO lấy dữ liệu thống kê
        ShareDAO dao = new ShareDAOImpl();
        List<Report> list = dao.reportShare();

        // Đẩy dữ liệu ra biến "reports" để JSP hiển thị
        req.setAttribute("reports", list);
        req.getRequestDispatcher("/views/report-share.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Bài này không có form post, nhưng cứ gọi lại doGet cho chắc
        doGet(req, resp);
    }
}