package com.example.motel.controllers;

import java.io.IOException;

import com.example.motel.models.dao.AdminDAO;
import com.example.motel.models.entities.Admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String account = req.getParameter("account");
        String password = req.getParameter("password");

        if (account == null || password == null || account.trim().isEmpty() || password.trim().isEmpty()) {
            req.setAttribute("error", "Vui lòng nhập đầy đủ tài khoản và mật khẩu.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        Admin admin = adminDAO.login(account.trim(), password.trim());

        if (admin == null) {
            req.setAttribute("error", "Tài khoản hoặc mật khẩu không chính xác!");
            req.setAttribute("account", account.trim());
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        } else {
            HttpSession httpSession = req.getSession(true);
            httpSession.setAttribute("loggedInAdmin", admin);
            httpSession.setAttribute("approverName", admin.getFullName());

            resp.sendRedirect(req.getContextPath() + "/rentals");
        }
    }
}
