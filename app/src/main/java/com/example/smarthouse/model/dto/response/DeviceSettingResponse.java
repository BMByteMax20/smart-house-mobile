package com.example.smarthouse.model.dto.response;

public class DeviceSettingResponse {
    private Long deviceSettingId;
    private Long deviceId;
    private String parameter;
    private String value;

    public Long getDeviceSettingId() { return deviceSettingId; }
    public Long getDeviceId() { return deviceId; }
    public String getParameter() { return parameter; }
    public String getValue() { return value; }
}