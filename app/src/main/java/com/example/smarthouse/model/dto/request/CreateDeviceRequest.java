package com.example.smarthouse.model.dto.request;

public class CreateDeviceRequest {
    private String name;
    private String uniqueId;
    private Long deviceTypeId;

    public CreateDeviceRequest(String name, String uniqueId, Long deviceTypeId) {
        this.name = name;
        this.uniqueId = uniqueId;
        this.deviceTypeId = deviceTypeId;
    }
}