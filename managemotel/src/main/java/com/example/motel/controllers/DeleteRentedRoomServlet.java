package com.example.motel.controllers;

import com.example.motel.models.dao.RentedRoomDAO;
import com.example.motel.models.dao.RoomDAO;
import com.example.motel.models.entities.Admin;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/rentals/delete")
public class DeleteRentedRoomServlet extends HttpServlet {

    private final RentedRoomDAO rentedRoomDAO = new RentedRoomDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        Admin loggedInAdmin = (session != null) ? (Admin) session.getAttribute("loggedInAdmin") : null;
        if (loggedInAdmin == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String[] selectedIds = req.getParameterValues("selectedIds");
        String[] selectedRoomIds = req.getParameterValues("selectedRoomIds");

        ArrayList<Integer> arrDeleted = new ArrayList<>();
        if (selectedIds != null) {
            for (String idRaw : selectedIds) {
                try {
                    int id = Integer.parseInt(idRaw.trim());
                    if (id > 0) {
                        arrDeleted.add(id);
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }

        if (!arrDeleted.isEmpty()) {
            boolean deleted = rentedRoomDAO.deleteRentedRoom(arrDeleted);
            if (deleted && selectedRoomIds != null) {
                for (String roomIdRaw : selectedRoomIds) {
                    try {
                        int roomId = Integer.parseInt(roomIdRaw.trim());
                        if (roomId > 0) {
                            roomDAO.updateStatusRoom(roomId, "Trống");
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        }

        resp.sendRedirect(req.getContextPath() + "/rentals?msg=deleted");
    }
}
