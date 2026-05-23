package com.example.menu;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    Context context;
    ArrayList<Task> list;
    DatabaseHelper db;

    public TaskAdapter(Context context, ArrayList<Task> list) {
        this.context = context;
        this.list = list;
        db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_task, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Task task = list.get(position);

        holder.txtTitle.setText(task.getTitle());
        holder.txtDate.setText(task.getDate());
        holder.checkBox.setChecked(task.isDone());

        // Coret kalau selesai
        if (task.isDone()) {
            holder.txtTitle.setPaintFlags(
                    holder.txtTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            holder.txtTitle.setPaintFlags(
                    holder.txtTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        // CHECKBOX PINDAH STATUS
        holder.checkBox.setOnClickListener(v -> {

            boolean isChecked = holder.checkBox.isChecked();

            db.updateStatus(task.getId(), isChecked ? 1 : 0);

            list.remove(holder.getAdapterPosition());
            notifyItemRemoved(holder.getAdapterPosition());
            notifyItemRangeChanged(holder.getAdapterPosition(), list.size());

            if (context instanceof MainActivity) {
                ((MainActivity) context).refreshFragments();
            }
        });

        // DELETE BUTTON
        holder.btnDelete.setOnClickListener(v -> {

            db.deleteTask(task.getId());

            int pos = holder.getAdapterPosition();
            list.remove(pos);
            notifyItemRemoved(pos);
            notifyItemRangeChanged(pos, list.size());

        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtDate;
        CheckBox checkBox;
        ImageView btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTitle = itemView.findViewById(R.id.textTask);
            txtDate = itemView.findViewById(R.id.textDate);
            checkBox = itemView.findViewById(R.id.checkTask);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}