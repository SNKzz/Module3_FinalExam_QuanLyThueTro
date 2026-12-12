package com.example.motel.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.example.motel.models.dao.AdminDAO;
import com.example.motel.models.dao.RentedRoomDAO;
import com.example.motel.models.entities.Admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile/edit")
public class EditProfileServlet extends HttpServlet {
    private final AdminDAO adminDAO = new AdminDAO();
    private final RentedRoomDAO rentedRoomDAO = new RentedRoomDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Admin loggedInAdmin = (session != null) ? (Admin) session.getAttribute("loggedInAdmin") : null;
        if (loggedInAdmin == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.setAttribute("lastName", loggedInAdmin.getLastName());
        req.setAttribute("firstName", loggedInAdmin.getFirstName());
        req.setAttribute("email", loggedInAdmin.getEmail());
        req.setAttribute("phone", loggedInAdmin.getPhone());
        req.setAttribute("address", loggedInAdmin.getAddress());
        req.getRequestDispatcher("/WEB-INF/views/edit-profile.jsp").forward(req, resp);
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

        String lastName = req.getParameter("lastName");
        String firstName = req.getParameter("firstName");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");

        ArrayList<String> errors = new ArrayList<>();

        String cleanLastName = lastName != null ? lastName.trim() : "";
        String cleanFirstName = firstName != null ? firstName.trim() : "";
        String cleanEmail = email != null ? email.trim() : "";
        String cleanPhone = phone != null ? phone.trim() : "";
        String cleanAddress = address != null ? address.trim() : "";

        if (cleanLastName.isEmpty()) {
            errors.add("Họ và tên đệm không được để trống.");
        } else if (cleanLastName.length() > 50) {
            errors.add("Họ và tên đệm không được vượt quá 50 ký tự.");
        }

        if (cleanFirstName.isEmpty()) {
            errors.add("Tên không được để trống.");
        } else if (cleanFirstName.length() > 50) {
            errors.add("Tên không được vượt quá 50 ký tự.");
        }

        if (!cleanEmail.isEmpty() && !cleanEmail.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            errors.add("Email không đúng định dạng.");
        }

        if (!cleanPhone.isEmpty() && !cleanPhone.matches("^0\\d{9,10}$")) {
            errors.add("Số điện thoại phải gồm 10-11 chữ số và bắt đầu bằng 0.");
        }

        if (cleanAddress.length() > 255) {
            errors.add("Địa chỉ không được vượt quá 255 ký tự.");
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("lastName", lastName);
            req.setAttribute("firstName", firstName);
            req.setAttribute("email", email);
            req.setAttribute("phone", phone);
            req.setAttribute("address", address);
            req.getRequestDispatcher("/WEB-INF/views/edit-profile.jsp").forward(req, resp);
            return;
        }

        String oldFullName = loggedInAdmin.getFullName();

        Admin updatedAdmin = new Admin();
        updatedAdmin.setId(loggedInAdmin.getId());
        updatedAdmin.setAccount(loggedInAdmin.getAccount());
        updatedAdmin.setPassword(loggedInAdmin.getPassword());
        updatedAdmin.setLastName(cleanLastName);
        updatedAdmin.setFirstName(cleanFirstName);
        updatedAdmin.setEmail(cleanEmail);
        updatedAdmin.setPhone(cleanPhone);
        updatedAdmin.setAddress(cleanAddress);

        if (adminDAO.updateProfile(updatedAdmin)) {
            loggedInAdmin.setLastName(cleanLastName);
            loggedInAdmin.setFirstName(cleanFirstName);
            loggedInAdmin.setEmail(cleanEmail);
            loggedInAdmin.setPhone(cleanPhone);
            loggedInAdmin.setAddress(cleanAddress);

            String newFullName = loggedInAdmin.getFullName();
            rentedRoomDAO.syncApproverName(oldFullName, newFullName);

            session.setAttribute("loggedInAdmin", loggedInAdmin);
            session.setAttribute("approverName", newFullName);
            req.setAttribute("successMessage", "Cập nhật hồ sơ và đồng bộ tên người duyệt thành công!");
        } else {
            errors.add("Không thể cập nhật hồ sơ, vui lòng thử lại.");
            req.setAttribute("errors", errors);
        }

        req.setAttribute("lastName", cleanLastName);
        req.setAttribute("firstName", cleanFirstName);
        req.setAttribute("email", cleanEmail);
        req.setAttribute("phone", cleanPhone);
        req.setAttribute("address", cleanAddress);
        req.getRequestDispatcher("/WEB-INF/views/edit-profile.jsp").forward(req, resp);
    }
}
