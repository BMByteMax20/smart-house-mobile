package com.example.smarthouse.activity;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.smarthouse.R;
import com.example.smarthouse.adapter.RoomAddingAdapter;
import com.example.smarthouse.model.dto.request.CreateRoomRequest;
import com.example.smarthouse.model.dto.request.CustomRoomTypeRequest;
import com.example.smarthouse.model.dto.response.CustomRoomTypeResponse;
import com.example.smarthouse.model.dto.response.RoomTypeResponse;
import com.example.smarthouse.api.RetrofitClient;
import com.example.smarthouse.util.SharedPrefsManager;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddingRoomActivity extends AppCompatActivity {
    private EditText etRoomName;
    private RecyclerView recyclerView;
    private RoomAddingAdapter adapter;
    private List<Object> allRoomTypes = new ArrayList<>();
    private Long selectedRoomTypeId = null;
    private boolean isCustomTypeSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adding_room);
        etRoomName = findViewById(R.id.etRoomName);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        loadAllRoomTypes();
    }

    private void loadAllRoomTypes() {
        long userId = SharedPrefsManager.getUserId(this);

        RetrofitClient.getInstance().getRoomTypes().enqueue(new Callback<List<RoomTypeResponse>>() {
            @Override
            public void onResponse(Call<List<RoomTypeResponse>> call, Response<List<RoomTypeResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    allRoomTypes.clear();
                    allRoomTypes.addAll(response.body());

                    RetrofitClient.getInstance().getCustomRoomTypes(userId).enqueue(new Callback<List<CustomRoomTypeResponse>>() {
                        @Override
                        public void onResponse(Call<List<CustomRoomTypeResponse>> call, Response<List<CustomRoomTypeResponse>> response) {
                            if (response.isSuccessful() && response.body() != null) {
                                allRoomTypes.addAll(response.body());
                            }
                            setupAdapter();
                        }
                        @Override
                        public void onFailure(Call<List<CustomRoomTypeResponse>> call, Throwable t) {
                            setupAdapter();
                        }
                    });
                }
            }
            @Override
            public void onFailure(Call<List<RoomTypeResponse>> call, Throwable t) {
                Toast.makeText(AddingRoomActivity.this, "Ошибка загрузки", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void onAddCustomTypeClick(android.view.View view) {
        showCreateCustomTypeDialog();
    }

    private void showCreateCustomTypeDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Новый тип комнаты");

        EditText input = new EditText(this);
        input.setHint("Введите название");
        builder.setView(input);


        builder.setPositiveButton("Создать", (dialog, which) -> {
            String name = input.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Введите название типа", Toast.LENGTH_SHORT).show();
                return;
            }
            createCustomRoomType(name);
        });
        builder.setNegativeButton("Отмена", null);
        builder.show();
    }

    public void saveRoom(android.view.View view) {
        String name = etRoomName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Введите название комнаты", Toast.LENGTH_SHORT).show();
            return;
        }
        if (selectedRoomTypeId == null) {
            Toast.makeText(this, "Выберите тип комнаты", Toast.LENGTH_SHORT).show();
            return;
        }

        long userId = SharedPrefsManager.getUserId(this);

        if (isCustomTypeSelected) {

            createCustomRoom(userId, name);
        } else {

            createStandardRoom(userId, name);
        }
    }

    private void createStandardRoom(long userId, String roomName) {
        RetrofitClient.getInstance().createRoom(userId, new CreateRoomRequest(roomName, selectedRoomTypeId))
                .enqueue(new Callback<>() {
                    @Override
                    public void onResponse(Call call, Response response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(AddingRoomActivity.this, "Комната создана", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(AddingRoomActivity.this, MainActivity.class));
                            finish();
                        } else {
                            Toast.makeText(AddingRoomActivity.this, "Ошибка создания комнаты", Toast.LENGTH_SHORT).show();
                        }
                    }
                    @Override
                    public void onFailure(Call call, Throwable t) {
                        Toast.makeText(AddingRoomActivity.this, "Ошибка сети: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void setupAdapter() {
        adapter = new RoomAddingAdapter(allRoomTypes,
                item -> {
                    if (item instanceof RoomTypeResponse) {
                        selectedRoomTypeId = ((RoomTypeResponse) item).getRoomTypeId();
                        isCustomTypeSelected = false;
                    } else if (item instanceof CustomRoomTypeResponse) {
                        selectedRoomTypeId = ((CustomRoomTypeResponse) item).getCustomRoomTypeId();
                        isCustomTypeSelected = true;
                    }
                },
                item -> {

                    if (item instanceof CustomRoomTypeResponse) {
                        CustomRoomTypeResponse type = (CustomRoomTypeResponse) item;
                        new AlertDialog.Builder(this)
                                .setTitle("Удалить тип")
                                .setMessage("Удалить тип \"" + type.getName() + "\"?")
                                .setPositiveButton("Да", (dialog, which) -> deleteCustomRoomType(type.getCustomRoomTypeId()))
                                .setNegativeButton("Нет", null)
                                .show();
                    }
                });
        recyclerView.setAdapter(adapter);
    }

    private void deleteCustomRoomType(Long customRoomTypeId) {
        RetrofitClient.getInstance().deleteCustomRoomType(customRoomTypeId)
                .enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(AddingRoomActivity.this, "Тип удален", Toast.LENGTH_SHORT).show();
                            loadAllRoomTypes();
                        } else {
                            Toast.makeText(AddingRoomActivity.this, "Ошибка удаления", Toast.LENGTH_SHORT).show();
                        }
                    }
                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        Toast.makeText(AddingRoomActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void createCustomRoomType(String name) {
        long userId = SharedPrefsManager.getUserId(this);

        RetrofitClient.getInstance().createCustomRoomType(userId, new CustomRoomTypeRequest(name))
                .enqueue(new Callback<CustomRoomTypeResponse>() {
                    @Override
                    public void onResponse(Call<CustomRoomTypeResponse> call, Response<CustomRoomTypeResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            Toast.makeText(AddingRoomActivity.this, "Тип комнаты создан", Toast.LENGTH_SHORT).show();
                            loadAllRoomTypes();
                        } else {
                            Toast.makeText(AddingRoomActivity.this, "Ошибка создания", Toast.LENGTH_SHORT).show();
                        }
                    }
                    @Override
                    public void onFailure(Call<CustomRoomTypeResponse> call, Throwable t) {
                        Toast.makeText(AddingRoomActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void createCustomRoom(long userId, String roomName) {

        RetrofitClient.getInstance().createCustomRoom(userId, new CreateRoomRequest(roomName, selectedRoomTypeId))
                .enqueue(new Callback<>() {
                    @Override
                    public void onResponse(Call call, Response response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(AddingRoomActivity.this, "Комната создана", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(AddingRoomActivity.this, MainActivity.class));
                            finish();
                        } else {
                            Toast.makeText(AddingRoomActivity.this, "Ошибка создания комнаты", Toast.LENGTH_SHORT).show();
                        }
                    }
                    @Override
                    public void onFailure(Call call, Throwable t) {
                        Toast.makeText(AddingRoomActivity.this, "Ошибка сети: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }


    public void backToMain(android.view.View view) {
        startActivity(new Intent(this, MainActivity.class));
    }
}