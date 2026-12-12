package com.example.motel.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.example.motel.models.dao.RentedRoomDAO;
import com.example.motel.models.dao.RoomDAO;
import com.example.motel.models.entities.Admin;
import com.example.motel.models.entities.RentedRoom;
import com.example.motel.models.entities.Room;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/rentals")
public class RentedRoomListServlet extends HttpServlet {
    private final RentedRoomDAO rentedRoomDAO = new RentedRoomDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession httpSession = req.getSession(false);
        Admin loggedInAdmin = (httpSession != null) ? (Admin) httpSession.getAttribute("loggedInAdmin") : null;
        if (loggedInAdmin == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String keyword = req.getParameter("keyword");
        ArrayList<RentedRoom> arrRentedRooms;
        if (keyword == null || keyword.trim().isEmpty()) {
            arrRentedRooms = rentedRoomDAO.getAllRentedRooms();
            req.setAttribute("keyword", "");
        } else {
            arrRentedRooms = rentedRoomDAO.searchRentedRooms(keyword.trim());
            req.setAttribute("keyword", keyword.trim());
        }

        ArrayList<Room> arrAllRooms = roomDAO.getAllRoom();
        ArrayList<Room> arrAvailableRooms = roomDAO.getAvaiableRoom();

        req.setAttribute("allRooms", arrAllRooms);
        req.setAttribute("rentals", arrRentedRooms);
        req.setAttribute("availableRooms", arrAvailableRooms);
        req.setAttribute("msg", req.getParameter("msg"));

        req.getRequestDispatcher("/WEB-INF/views/rentals.jsp").forward(req, resp);

    }
}
