package com.example.motel.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import com.example.motel.models.dao.RentedRoomDAO;
import com.example.motel.models.entities.Admin;
import com.example.motel.models.entities.RentedRoom;
import com.example.motel.validators.RoomRentalValidator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/rentals/edit")
public class EditRentedRoomServlet extends HttpServlet {
    private static final DateTimeFormatter DD_MM_YYYY = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private final RentedRoomDAO rentedRoomDAO = new RentedRoomDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Admin loggedInAdmin = (session != null) ? (Admin) session.getAttribute("loggedInAdmin") : null;
        if (loggedInAdmin == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String idRaw = req.getParameter("id");
        if (idRaw == null || idRaw.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/rentals");
            return;
        }

        try {
            int id = Integer.parseInt(idRaw.trim());
            RentedRoom rental = rentedRoomDAO.getRentedRoomById(id);
            if (rental == null) {
                resp.sendRedirect(req.getContextPath() + "/rentals");
                return;
            }

            req.setAttribute("rentalId", rental.getId());
            req.setAttribute("roomId", rental.getIdRoom());
            req.setAttribute("oldNameRenter", rental.getNameRenter());
            req.setAttribute("oldPhone", rental.getPhone());
            req.setAttribute("oldDateStart",
                    rental.getDateStart() != null ? rental.getDateStart().format(DD_MM_YYYY) : "");
            req.setAttribute("oldPaymentMethod", rental.getPaymentMethod());
            req.setAttribute("oldNote", rental.getNote() != null ? rental.getNote() : "");

            req.getRequestDispatcher("/WEB-INF/views/edit-rental.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/rentals");
        }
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

        String idRaw = req.getParameter("id");
        String idRoomRaw = req.getParameter("idRoom");
        String nameRenter = req.getParameter("nameRenter");
        String phone = req.getParameter("phone");
        String dateStart = req.getParameter("dateStart");
        String paymentMethod = req.getParameter("paymentMethod");
        String note = req.getParameter("note");

        ArrayList<String> errors = RoomRentalValidator.validate(nameRenter, phone, dateStart, paymentMethod, note);

        int id = 0;
        try {
            id = Integer.parseInt(idRaw.trim());
        } catch (Exception e) {
            errors.add("ID bản ghi thuê phòng không hợp lệ.");
        }

        int idRoom = 0;
        try {
            idRoom = Integer.parseInt(idRoomRaw.trim());
        } catch (Exception e) {
            errors.add("Mã phòng trọ không hợp lệ.");
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("rentalId", id);
            req.setAttribute("roomId", idRoom > 0 ? idRoom : 0);
            req.setAttribute("oldNameRenter", nameRenter);
            req.setAttribute("oldPhone", phone);
            req.setAttribute("oldDateStart", dateStart);
            req.setAttribute("oldPaymentMethod", paymentMethod);
            req.setAttribute("oldNote", note);
            req.getRequestDispatcher("/WEB-INF/views/edit-rental.jsp").forward(req, resp);
            return;
        }

        LocalDate parsedDate = RoomRentalValidator.parseDate(dateStart.trim());
        RentedRoom updated = new RentedRoom();
        updated.setId(id);
        updated.setIdRoom(idRoom);
        updated.setNameRenter(nameRenter.trim());
        updated.setPhone(phone.trim());
        updated.setDateStart(parsedDate);
        updated.setPaymentMethod(paymentMethod.trim());
        updated.setNote(note == null ? "" : note.trim());
        updated.setNameApprover(loggedInAdmin.getFullName());

        if (rentedRoomDAO.updateRentedRoom(updated)) {
            resp.sendRedirect(req.getContextPath() + "/rentals?msg=updated");
        } else {
            errors.add("Không thể cập nhật thông tin thuê phòng, vui lòng thử lại!");
            req.setAttribute("errors", errors);
            req.setAttribute("rentalId", id);
            req.setAttribute("roomId", idRoom);
            req.setAttribute("oldNameRenter", nameRenter);
            req.setAttribute("oldPhone", phone);
            req.setAttribute("oldDateStart", dateStart);
            req.setAttribute("oldPaymentMethod", paymentMethod);
            req.setAttribute("oldNote", note);
            req.getRequestDispatcher("/WEB-INF/views/edit-rental.jsp").forward(req, resp);
        }
    }
}
