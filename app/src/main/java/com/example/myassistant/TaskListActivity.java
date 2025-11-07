package com.example.myassistant;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myassistant.adapter.TaskAdapter;
import com.example.myassistant.api.ApiService;
import com.example.myassistant.api.RetrofitClient;
import com.example.myassistant.model.Task;
import com.example.myassistant.model.TaskResponse;

import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TaskListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private List<Task> taskList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        recyclerView = findViewById(R.id.recyclerViewTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TaskAdapter(this, taskList);
        recyclerView.setAdapter(adapter);

        fetchTasks();
    }

    private void fetchTasks() {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        String token = prefs.getString("token", null);

        ApiService apiService = RetrofitClient.getInstance(token).create(ApiService.class);
        apiService.getTasks().enqueue(new Callback<TaskResponse>() {
            @Override
            public void onResponse(Call<TaskResponse> call, Response<TaskResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    taskList.clear();
                    taskList.addAll(response.body().getTasks());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(TaskListActivity.this, "❌ Failed to load tasks", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TaskResponse> call, Throwable t) {
                TextView taskMessage = findViewById(R.id.taskMessage);
                taskMessage.setText("⚠ Error: " + t.getMessage());
                Toast.makeText(TaskListActivity.this, "⚠ Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
