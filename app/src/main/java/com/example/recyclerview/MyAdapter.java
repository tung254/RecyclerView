package com.example.recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

    private final RecyclerViewInterface recyclerViewInterface;
    Context context;
    ArrayList<ProgrammingLanguage> programmingLanguages;

    public MyAdapter(Context context, ArrayList<ProgrammingLanguage> programmingLanguages,
                     RecyclerViewInterface recyclerViewInterface) {
        this.context = context;
        this.programmingLanguages = programmingLanguages;
        this.recyclerViewInterface = recyclerViewInterface;
    }

    @NonNull
    @Override
    public MyAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Gán layout (list_item.xml) cho mỗi hàng
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.list_item, parent, false);
        return new MyAdapter.MyViewHolder(view, recyclerViewInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull MyAdapter.MyViewHolder holder, int position) {
        // Gán dữ liệu cho các view trong layout
        ProgrammingLanguage lang = programmingLanguages.get(position);
        holder.tvName.setText(lang.getName());
        holder.tvDescription.setText(lang.getDescription());
        holder.imageView.setImageResource(lang.getImage());
    }

    @Override
    public int getItemCount() {
        return programmingLanguages.size();
    }

    // Lớp ViewHolder này giữ các tham chiếu đến các view trong layout (list_item.xml)
    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView tvName, tvDescription;

        public MyViewHolder(@NonNull View itemView, RecyclerViewInterface recyclerViewInterface) {
            super(itemView);
            imageView = itemView.findViewById(R.id.item_image);
            tvName = itemView.findViewById(R.id.item_title);
            tvDescription = itemView.findViewById(R.id.item_description);

            // Thiết lập sự kiện click cho toàn bộ item
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (recyclerViewInterface != null) {
                        int pos = getAdapterPosition();
                        if (pos != RecyclerView.NO_POSITION) {
                            recyclerViewInterface.onItemClick(pos);
                        }
                    }
                }
            });
        }
    }
}