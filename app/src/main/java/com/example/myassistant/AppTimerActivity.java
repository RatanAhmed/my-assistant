package com.example.myassistant;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class AppTimerActivity extends AppCompatActivity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_timer);

        textView = findViewById(R.id.textView);

        String packageName = getIntent().getStringExtra("packageName");
        String appName = getIntent().getStringExtra("appName");

        long usageTime = getAppUsageTime(packageName);

        if (usageTime == -1) {
            textView.setText("Usage access not granted.\n\nPlease allow access in Settings.");
            startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS));
        } else {
            String timeFormatted = formatTime(usageTime);
            textView.setText(appName + "\n\nUsed Today: " + timeFormatted);
        }
    }

    private long getAppUsageTime(String packageName) {
        UsageStatsManager usageStatsManager =
                (UsageStatsManager) getSystemService(Context.USAGE_STATS_SERVICE);

        if (usageStatsManager == null) return -1;

        long endTime = System.currentTimeMillis();
        long startTime = endTime - TimeUnit.DAYS.toMillis(1);

        List<UsageStats> stats = usageStatsManager.queryUsageStats(
                UsageStatsManager.INTERVAL_DAILY, startTime, endTime);

        if (stats == null || stats.isEmpty()) return -1;

        for (UsageStats usageStat : stats) {
            if (usageStat.getPackageName().equals(packageName)) {
                return usageStat.getTotalTimeInForeground();
            }
        }
        return 0;
    }

    private String formatTime(long millis) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(millis) % 60;
        long hours = minutes / 60;
        minutes = minutes % 60;

        return String.format("%02dh %02dm %02ds", hours, minutes, seconds);
    }
}
