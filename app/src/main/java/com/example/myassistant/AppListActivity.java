package com.example.myassistant;


import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myassistant.adapter.AppListAdapter;
import com.example.myassistant.model.AppInfo;

import java.util.ArrayList;
import java.util.List;

public class AppListActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private AppListAdapter adapter;
    private List<AppInfo> appList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_list);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        appList = getInstalledApps();
        adapter = new AppListAdapter(this, appList);
        recyclerView.setAdapter(adapter);

        Button startTimerButton = findViewById(R.id.startTimerButton);
        startTimerButton.setOnClickListener(v -> {
            List<AppInfo> selectedApps = adapter.getSelectedApps();

            if (selectedApps.isEmpty()) {
                Toast.makeText(this, "Please select at least one app", Toast.LENGTH_SHORT).show();
                return;
            }

            // You could save the selected apps locally (SharedPreferences or Room)
            for (AppInfo app : selectedApps) {
                Log.d("AppTimer", app.getName() + " timer set for 5 minutes");
            }

            Toast.makeText(this, "Timers set for " + selectedApps.size() + " apps!", Toast.LENGTH_SHORT).show();
        });
    }

    private List<AppInfo> getInstalledApps() {
        List<AppInfo> list = new ArrayList<>();
        PackageManager pm = getPackageManager();
        List<PackageInfo> packages = pm.getInstalledPackages(0);

        for (PackageInfo pkgInfo : packages) {
            ApplicationInfo appInfo = pkgInfo.applicationInfo;
            // Filter only user-installed apps
            if ((appInfo.flags & ApplicationInfo.FLAG_SYSTEM) == 0) {
                String appName = appInfo.loadLabel(pm).toString();
                list.add(new AppInfo(appName, appInfo.packageName, appInfo.loadIcon(pm)));
            }
        }
        return list;
    }
}
