
package com.example.commonscreenapp;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {

    private List<item_app> appList;

    public AppAdapter(List<item_app> appList) {
        this.appList = appList;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_app, parent, false);

        if (parent.getContext() instanceof Activity) {
            ((Activity) parent.getContext()).registerForContextMenu(view);
        }

        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {

        item_app item = appList.get(position);

        holder.tvAppName.setText(item.getAppName());

        // Context Menu
        holder.itemView.setTag(position);

        holder.itemView.setOnLongClickListener(v -> {
            v.showContextMenu();
            return true;
        });

        // Popup Menu
        holder.btnPopupMenu.setOnClickListener(v -> {

            int currentPosition = holder.getAdapterPosition();

            if (currentPosition == RecyclerView.NO_POSITION) {
                return;
            }

            PopupMenu popupMenu = new PopupMenu(v.getContext(), v);

            popupMenu.getMenu().add("View Details");
            popupMenu.getMenu().add("Edit");
            popupMenu.getMenu().add("Delete");

            popupMenu.setOnMenuItemClickListener(menuItem -> {

                String selected = menuItem.getTitle().toString();

                if (selected.equals("View Details")) {

                    Toast.makeText(v.getContext(),
                            appList.get(currentPosition).getAppName(),
                            Toast.LENGTH_SHORT).show();

                } else if (selected.equals("Edit")) {

                    Toast.makeText(v.getContext(),
                            "Edit Selected",
                            Toast.LENGTH_SHORT).show();

                } else if (selected.equals("Delete")) {

                    int latestPosition = holder.getAdapterPosition();

                    if (latestPosition != RecyclerView.NO_POSITION) {

                        appList.remove(latestPosition);
                        notifyItemRemoved(latestPosition);

                        Toast.makeText(v.getContext(),
                                "Item Deleted Successfully",
                                Toast.LENGTH_SHORT).show();
                    }
                }

                return true;
            });

            popupMenu.show();
        });
    }

    @Override
    public int getItemCount() {
        return appList.size();
    }

    public static class AppViewHolder extends RecyclerView.ViewHolder {

        TextView tvAppName;
        ImageButton btnPopupMenu;

        public AppViewHolder(@NonNull View itemView) {
            super(itemView);

            tvAppName = itemView.findViewById(R.id.tvAppName);
            btnPopupMenu = itemView.findViewById(R.id.btnPopupMenu);
        }
    }
}
