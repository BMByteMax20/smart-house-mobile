package com.example.smarthouse.api;

import com.example.smarthouse.model.dto.request.*;
import com.example.smarthouse.model.dto.response.*;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.*;
import java.util.List;
import java.util.Map;

public interface ApiService {
    @POST("/api/v1/auth/register")
    Call<AuthResponse> register(@Body RegisterRequest request);

    @POST("/api/v1/auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);

    @GET("/api/v1/users/{userId}")
    Call<UserResponse> getUser(@Path("userId") Long userId);

    @PUT("/api/v1/users/{userId}/address")
    Call<ResponseBody> updateAddress(@Path("userId") Long userId, @Body String address);

    @GET("/api/v1/users/{userId}/rooms")
    Call<List<RoomResponse>> getUserRooms(@Path("userId") Long userId);

    @POST("/api/v1/users/{userId}/room")
    Call<RoomResponse> createRoom(@Path("userId") Long userId, @Body CreateRoomRequest request);

    @DELETE("/api/v1/rooms/{roomId}")
    Call<Void> deleteRoom(@Path("roomId") Long roomId);

    @GET("/api/v1/room-types")
    Call<List<RoomTypeResponse>> getRoomTypes();

    @GET("/api/v1/rooms/{roomId}/devices")
    Call<List<DeviceResponse>> getRoomDevices(@Path("roomId") Long roomId);

    @POST("/api/v1/rooms/{roomId}/device")
    Call<DeviceResponse> createDevice(@Path("roomId") Long roomId, @Body CreateDeviceRequest request);

    @DELETE("/api/v1/devices/{deviceId}")
    Call<Void> deleteDevice(@Path("deviceId") Long deviceId);

    @GET("/api/v1/device-types")
    Call<List<DeviceTypeResponse>> getDeviceTypes();

    @GET("/api/v1/devices/{deviceId}/settings")
    Call<List<DeviceSettingResponse>> getDeviceSettings(@Path("deviceId") Long deviceId);

    @PUT("/api/v1/devices/{deviceId}/settings")
    Call<List<DeviceSettingResponse>> updateDeviceSettings(@Path("deviceId") Long deviceId, @Body UpdateDeviceSettingsRequest request);

    @PUT("/api/v1/users/{userId}")
    Call<UserResponse> updateUserAccount(@Path("userId") Long userId, @Body UpdateAccountRequest request);

    @GET("/api/v1/custom-room-types/users/{userId}")
    Call<List<CustomRoomTypeResponse>> getCustomRoomTypes(@Path("userId") Long userId);

    @POST("/api/v1/custom-room-types/users/{userId}")
    Call<CustomRoomTypeResponse> createCustomRoomType(@Path("userId") Long userId, @Body CustomRoomTypeRequest request);

    @POST("/api/v1/users/{userId}/custom-room")
    Call<RoomResponse> createCustomRoom(@Path("userId") Long userId, @Body CreateRoomRequest request);

    @DELETE("/api/v1/custom-room-types/{customRoomTypeId}")
    Call<Void> deleteCustomRoomType(@Path("customRoomTypeId") Long customRoomTypeId);
}