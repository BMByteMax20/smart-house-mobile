package com.example.smarthouse.model.dto.response;

public class RoomResponse {
    private Long roomId;
    private Long userId;
    private Long roomTypeId;
    private String name;
    private boolean isCustom;  // 👈 ДОБАВИТЬ

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getRoomTypeId() { return roomTypeId; }
    public void setRoomTypeId(Long roomTypeId) { this.roomTypeId = roomTypeId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isCustom() { return isCustom; }
    public void setCustom(boolean custom) { isCustom = custom; }
}