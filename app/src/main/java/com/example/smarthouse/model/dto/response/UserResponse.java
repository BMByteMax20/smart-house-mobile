package com.example.smarthouse.model.dto.response;

public class UserResponse {
    private Long userId;
    private String username;
    private String email;
    private String address;
    private byte[] avatarData;

    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public byte[] getAvatarData() { return avatarData; }
    public void setAvatarData(byte[] avatarData) { this.avatarData = avatarData; }
}