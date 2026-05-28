package com.example.smarthouse.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.smarthouse.R;
import com.example.smarthouse.adapter.DeviceAddingAdapter;
import com.example.smarthouse.model.dto.request.CreateDeviceRequest;
import com.example.smarthouse.model.dto.response.DeviceTypeResponse;
import com.example.smarthouse.api.RetrofitClient;
import com.example.smarthouse.util.SharedPrefsManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddingDeviceActivity extends AppCompatActivity {
    private EditText etDeviceName, etDeviceId;
    private RecyclerView recyclerView;
    private DeviceAddingAdapter adapter;
    private List<DeviceTypeResponse> deviceTypes = new ArrayList<>();
    private Long selectedDeviceTypeId = null;
    private Long roomId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adding_device);
        roomId = getIntent().getLongExtra("roomId", -1);
        etDeviceName = findViewById(R.id.etDeviceName);
        etDeviceId = findViewById(R.id.etDeviceId);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        RetrofitClient.getInstance().getDeviceTypes()
                .enqueue(new Callback<List<DeviceTypeResponse>>() {
                    @Override
                    public void onResponse(Call<List<DeviceTypeResponse>> call, Response<List<DeviceTypeResponse>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            deviceTypes.clear();
                            deviceTypes.addAll(response.body());

                            List<Long> clickableIds = Arrays.asList(4L, 5L);
                            adapter = new DeviceAddingAdapter(deviceTypes,
                                    deviceTypeId -> selectedDeviceTypeId = deviceTypeId,
                                    clickableIds);
                            recyclerView.setAdapter(adapter);
                        } else {
                            Toast.makeText(AddingDeviceActivity.this, "Ошибка загрузки типов", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<List<DeviceTypeResponse>> call, Throwable t) {
                        Toast.makeText(AddingDeviceActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    public void saveDevice(android.view.View view) {
        String name = etDeviceName.getText().toString().trim();
        String uniqueId = etDeviceId.getText().toString().trim();
        if (name.isEmpty() || uniqueId.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }
        if (selectedDeviceTypeId == null) {
            Toast.makeText(this, "Выберите тип устройства", Toast.LENGTH_SHORT).show();
            return;
        }

        RetrofitClient.getInstance().createDevice(roomId, new CreateDeviceRequest(name, uniqueId, selectedDeviceTypeId))
                .enqueue(new Callback<>() {
                    @Override
                    public void onResponse(Call call, Response response) {
                        if (response.isSuccessful()) {
                            finish();
                        } else {
                            Toast.makeText(AddingDeviceActivity.this, "Ошибка создания", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call call, Throwable t) {
                        Toast.makeText(AddingDeviceActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    public void backToDevice(android.view.View view) {
        finish();
    }
}