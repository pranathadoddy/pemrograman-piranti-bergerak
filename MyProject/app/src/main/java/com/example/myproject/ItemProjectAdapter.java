package com.example.myproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ItemProjectAdapter extends RecyclerView.Adapter<ItemProjectAdapter.ProjectItemViewHolder> {

    private  ItemProject[] itemProjects;

    public ItemProjectAdapter(ItemProject[] itemProjects) {
        this.itemProjects = itemProjects;
    }

    @NonNull
    @Override
    public ProjectItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_project, parent, false);

        return new ProjectItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectItemViewHolder holder, int position) {
        holder.bind(itemProjects[position]);
    }

    @Override
    public int getItemCount() {
        return itemProjects.length;
    }

    static class ProjectItemViewHolder extends RecyclerView.ViewHolder{

        TextView appTitle;
        TextView appDescription;
        ImageView appImage;

        public ProjectItemViewHolder(@NonNull View itemView) {
            super(itemView);

            appImage = itemView.findViewById(R.id.image_view_content);
            appTitle = itemView.findViewById(R.id.text_view_title);
            appDescription = itemView.findViewById(R.id.text_view_description);
        }

        public void bind(ItemProject itemProject){
            appTitle.setText(itemProject.title);
            appDescription.setText(itemProject.description);
            appImage.setImageResource(itemProject.image);
        }
    }
}
