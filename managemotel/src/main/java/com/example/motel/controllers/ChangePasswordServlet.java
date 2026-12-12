package com.example.motel.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.example.motel.models.dao.AdminDAO;
import com.example.motel.models.entities.Admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile/change-password")
public class ChangePasswordServlet extends HttpServlet {
    private final AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Admin loggedInAdmin = (session != null) ? (Admin) session.getAttribute("loggedInAdmin") : null;
        if (loggedInAdmin == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.getRequestDispatcher("/WEB-INF/views/change-password.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        Admin loggedInAdmin = (session != null) ? (Admin) session.getAttribute("loggedInAdmin") : null;
        if (loggedInAdmin == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String currentPassword = req.getParameter("currentPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");

        ArrayList<String> errors = new ArrayList<>();

        if (currentPassword == null || currentPassword.isEmpty()) {
            errors.add("Vui lòng nhập mật khẩu hiện tại.");
        } else if (!currentPassword.equals(loggedInAdmin.getPassword())) {
            errors.add("Mật khẩu hiện tại không chính xác.");
        }

        if (newPassword == null || newPassword.length() < 6) {
            errors.add("Mật khẩu mới phải có ít nhất 6 ký tự.");
        } else if (currentPassword != null && newPassword.equals(currentPassword)) {
            errors.add("Mật khẩu mới không được trùng mật khẩu hiện tại.");
        }

        if (confirmPassword == null || !confirmPassword.equals(newPassword)) {
            errors.add("Xác nhận mật khẩu mới không khớp.");
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.getRequestDispatcher("/WEB-INF/views/change-password.jsp").forward(req, resp);
            return;
        }

        if (adminDAO.updatePassword(loggedInAdmin.getId(), newPassword)) {
            session.invalidate();
            resp.sendRedirect(req.getContextPath() + "/login?msg=password_changed");
            return;
        } else {
            errors.add("Không thể đổi mật khẩu, vui lòng thử lại.");
            req.setAttribute("errors", errors);
        }

        req.getRequestDispatcher("/WEB-INF/views/change-password.jsp").forward(req, resp);
    }
}
