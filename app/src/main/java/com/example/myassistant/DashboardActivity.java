package com.example.myassistant;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        Button appListBtn, taskButton;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        taskButton = findViewById(R.id.taskButton);
        taskButton.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, TaskListActivity.class);
            startActivity(intent);
        });

        appListBtn = findViewById(R.id.appListBtn);
        appListBtn.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AppListActivity.class);
            startActivity(intent);
        });
    }
}
