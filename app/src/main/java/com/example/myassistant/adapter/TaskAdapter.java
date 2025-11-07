package com.example.myassistant.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myassistant.R;
import com.example.myassistant.model.Task;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    private final Context context;
    private final List<Task> taskList;
//    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Task task);
    }

    public TaskAdapter(Context context, List<Task> taskList) {
        this.context = context;
        this.taskList = taskList;
//        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskAdapter.ViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvDetails.setText(task.getDetails());
        holder.tvDateTime.setText(task.getDate() + " " + task.getTime());
        holder.tvPriority.setText("Priority: " + task.getPriority());
        holder.tvStatus.setText("Status: " + task.getStatus());

        // ✅ Enable or disable the checkbox based on status
        if ("Pending".equalsIgnoreCase(task.getStatus())) {
            holder.appCheckBox.setEnabled(true);
            holder.appCheckBox.setAlpha(1f); // full opacity
        } else {
            holder.appCheckBox.setEnabled(false);
            holder.appCheckBox.setChecked(true);
            holder.appCheckBox.setAlpha(0.5f); // visually dimmed
        }

        // Optional: handle checkbox checked change
        holder.appCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // update task or call API
            }
        });
//        holder.itemView.setOnClickListener(v -> listener.onItemClick(task));
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDetails, tvDateTime, tvPriority, tvStatus;
        CheckBox appCheckBox;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDetails = itemView.findViewById(R.id.tvDetails);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            appCheckBox = itemView.findViewById(R.id.appCheckBox);
        }
    }
}