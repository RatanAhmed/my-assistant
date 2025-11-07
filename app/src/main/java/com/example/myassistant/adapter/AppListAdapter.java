package com.example.myassistant.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myassistant.AppTimerActivity;
import com.example.myassistant.R;
import com.example.myassistant.model.AppInfo;

import java.util.ArrayList;
import java.util.List;

public class AppListAdapter extends RecyclerView.Adapter<AppListAdapter.ViewHolder> {

    private Context context;
    private List<AppInfo> appList;
    private List<AppInfo> selectedApps = new ArrayList<>();

    public AppListAdapter(Context context, List<AppInfo> appList) {
        this.context = context;
        this.appList = appList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_app, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AppInfo app = appList.get(position);
        holder.appName.setText(app.getName());
        holder.appIcon.setImageDrawable(app.getIcon());
        holder.appCheckBox.setChecked(selectedApps.contains(app));

        holder.itemView.setOnClickListener(v -> {
            holder.appCheckBox.performClick();
        });

        holder.appCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                if (!selectedApps.contains(app))
                    selectedApps.add(app);
            } else {
                selectedApps.remove(app);
            }
        });
    }

    @Override
    public int getItemCount() {
        return appList.size();
    }

    public List<AppInfo> getSelectedApps() {
        return selectedApps;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView appIcon;
        TextView appName;
        CheckBox appCheckBox;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            appIcon = itemView.findViewById(R.id.appIcon);
            appName = itemView.findViewById(R.id.appName);
            appCheckBox = itemView.findViewById(R.id.appCheckBox);
        }
    }
}