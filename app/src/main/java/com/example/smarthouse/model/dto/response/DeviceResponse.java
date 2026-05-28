package com.example.smarthouse.model.dto.response;

public class DeviceResponse {
    private Long deviceId;
    private Long deviceTypeId;
    private Long roomId;
    private String name;
    private String uniqueId;

    public Long getDeviceId() { return deviceId; }
    public Long getDeviceTypeId() { return deviceTypeId; }
    public Long getRoomId() { return roomId; }
    public String getName() { return name; }
    public String getUniqueId() { return uniqueId; }
}