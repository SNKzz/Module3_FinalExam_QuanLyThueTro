package com.example.motel.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import com.example.motel.models.dao.RentedRoomDAO;
import com.example.motel.models.dao.RoomDAO;
import com.example.motel.models.entities.Admin;
import com.example.motel.models.entities.RentedRoom;
import com.example.motel.validators.RoomRentalValidator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/rentals/create")
public class CreateRentedRoomServlet extends HttpServlet {
    private final RentedRoomDAO rentedRoomDAO = new RentedRoomDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession httpSession = req.getSession(false);
        Admin loggedInAdmin = (httpSession == null) ? null : (Admin) httpSession.getAttribute("loggedInAdmin");
        if (loggedInAdmin == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String idRoomChosen = req.getParameter("roomId");
        if (idRoomChosen == null || idRoomChosen.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/rentals");
            return;
        }

        try {
            int roomId = Integer.parseInt(idRoomChosen.trim());
            if (roomId <= 0) {
                resp.sendRedirect(req.getContextPath() + "/rentals");
                return;
            }
            req.setAttribute("roomId", roomId);
            req.getRequestDispatcher("/WEB-INF/views/create-rental.jsp").forward(req, resp);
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

        String idRoomRaw = req.getParameter("idRoom");
        String nameRenter = req.getParameter("nameRenter");
        String phone = req.getParameter("phone");
        String dateStart = req.getParameter("dateStart");
        String paymentMethod = req.getParameter("paymentMethod");
        String note = req.getParameter("note");

        ArrayList<String> errors = RoomRentalValidator.validate(
                nameRenter, phone, dateStart, paymentMethod, note);

        int idRoom = 0;
        if (idRoomRaw == null || idRoomRaw.trim().isEmpty()) {
            errors.add("Không tìm thấy thông tin phòng trọ cần cho thuê.");
        } else {
            try {
                idRoom = Integer.parseInt(idRoomRaw.trim());
                if (idRoom <= 0) {
                    errors.add("Mã phòng trọ không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                errors.add("Mã phòng trọ không hợp lệ.");
            }
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("roomId", idRoom > 0 ? idRoom : idRoomRaw);
            req.setAttribute("oldNameRenter", nameRenter);
            req.setAttribute("oldPhone", phone);
            req.setAttribute("oldDateStart", dateStart);
            req.setAttribute("oldPaymentMethod", paymentMethod);
            req.setAttribute("oldNote", note);

            req.getRequestDispatcher("/WEB-INF/views/create-rental.jsp").forward(req, resp);
            return;
        }

        LocalDate parsedDate = RoomRentalValidator.parseDate(dateStart.trim());
        String approverName = (loggedInAdmin.getFullName());

        RentedRoom newRental = new RentedRoom();
        newRental.setIdRoom(idRoom);
        newRental.setNameRenter(nameRenter.trim());
        newRental.setPhone(phone.trim());
        newRental.setDateStart(parsedDate);
        newRental.setPaymentMethod(paymentMethod.trim());
        newRental.setNote(note == null ? "" : note.trim());
        newRental.setNameApprover(approverName);

        boolean inserted = rentedRoomDAO.addRentedRoom(newRental);
        if (inserted) {
            roomDAO.updateStatusRoom(idRoom, "Đang thuê");
            resp.sendRedirect(req.getContextPath() + "/rentals?msg=created");
        } else {
            errors.add("Không thể lưu thông tin thuê phòng, vui lòng thử lại !");
            req.setAttribute("errors", errors);
            req.setAttribute("roomId", idRoom);
            req.setAttribute("oldNameRenter", nameRenter);
            req.setAttribute("oldPhone", phone);
            req.setAttribute("oldDateStart", dateStart);
            req.setAttribute("oldPaymentMethod", paymentMethod);
            req.setAttribute("oldNote", note);
            req.getRequestDispatcher("/WEB-INF/views/create-rental.jsp").forward(req, resp);
        }

    }
}
