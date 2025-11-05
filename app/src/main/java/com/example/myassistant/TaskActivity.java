package com.example.myassistant;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myassistant.api.ApiService;
import com.example.myassistant.api.RetrofitClient;
import com.example.myassistant.model.Task;
import com.example.myassistant.model.User;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class TaskActivity extends AppCompatActivity {
    private ListView taskListView;
    private ArrayAdapter<String> adapter;
    private List<String> taskTitles = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);

        taskListView = findViewById(R.id.taskListView);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, taskTitles);
        taskListView.setAdapter(adapter);

        fetchTasks();
    }

    private void fetchTasks() {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        String token = prefs.getString("token", null);

        ApiService apiService = RetrofitClient.getInstance(token).create(ApiService.class);

        apiService.getTasks().enqueue(new Callback<List<Task>>() {
            @Override
            public void onResponse(Call<List<Task>> call, Response<List<Task>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    taskTitles.clear();
                    for (Task task : response.body()) {
                        taskTitles.add(task.getTitle());
                    }
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(TaskActivity.this, "❌ Failed to load tasks", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Task>> call, Throwable t) {
                Toast.makeText(TaskActivity.this, "⚠ Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
