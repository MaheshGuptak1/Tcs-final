package com.example.hotelmanagement.web;

public class RoomDto {
    private Long id;
    private String roomNumber;
    private Long hotelId;
    private Long roomTypeId;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Long getHotelId() { return hotelId; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }
    public Long getRoomTypeId() { return roomTypeId; }
    public void setRoomTypeId(Long roomTypeId) { this.roomTypeId = roomTypeId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

