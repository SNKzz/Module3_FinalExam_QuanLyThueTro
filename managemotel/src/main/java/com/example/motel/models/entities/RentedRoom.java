package com.example.motel.models.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RentedRoom {
    private static final DateTimeFormatter DISPLAY_DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private int id;
    private int idRoom;
    private String nameRenter;
    private String phone;
    private LocalDate dateStart;
    private String paymentMethod;
    private String note;
    private String nameApprover;

    public int getId() {
        return id;
    }

    public int getIdRoom() {
        return idRoom;
    }

    public String getNameRenter() {
        return nameRenter;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getDateStart() {
        return dateStart;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getNote() {
        return note;
    }

    public String getNameApprover() {
        return nameApprover;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdRoom(int idRoom) {
        this.idRoom = idRoom;
    }

    public void setNameRenter(String nameRenter) {
        this.nameRenter = nameRenter;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setDateStart(LocalDate dateStart) {
        this.dateStart = dateStart;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setNameApprover(String nameApprover) {
        this.nameApprover = nameApprover;
    }

    public String getRoomCode() {
        return String.format("PT-%03d", this.getIdRoom());
    }

    public String getFormattedDateStart() {
        if (this.getDateStart() != null) {
            return this.getDateStart().format(DISPLAY_DATE_FORMAT);
        }
        return null;
    }
}
