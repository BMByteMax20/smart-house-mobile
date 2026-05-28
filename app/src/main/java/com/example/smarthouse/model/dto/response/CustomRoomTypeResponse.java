package com.example.smarthouse.model.dto.response;

public class CustomRoomTypeResponse {
    private Long customRoomTypeId;
    private Long userId;
    private String name;

    public Long getCustomRoomTypeId() { return customRoomTypeId; }
    public void setCustomRoomTypeId(Long customRoomTypeId) { this.customRoomTypeId = customRoomTypeId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}