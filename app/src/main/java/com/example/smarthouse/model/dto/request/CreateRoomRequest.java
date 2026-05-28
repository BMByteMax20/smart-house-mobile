package com.example.smarthouse.model.dto.request;

public class CreateRoomRequest {
    private String name;
    private Long roomTypeId;

    public CreateRoomRequest(String name, Long roomTypeId) {
        this.name = name;
        this.roomTypeId = roomTypeId;
    }
}