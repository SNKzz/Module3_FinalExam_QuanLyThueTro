package com.example.motel.models.entities;

public class Room {
    private int id;
    private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRoomCode() {
        return String.format("PT-%03d", this.getId());
    }
}
