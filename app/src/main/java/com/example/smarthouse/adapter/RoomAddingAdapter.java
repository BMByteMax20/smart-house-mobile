package com.example.smarthouse.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.smarthouse.R;
import com.example.smarthouse.model.dto.response.CustomRoomTypeResponse;
import com.example.smarthouse.model.dto.response.RoomTypeResponse;
import com.squareup.picasso.Picasso;
import java.util.List;

public class RoomAddingAdapter extends RecyclerView.Adapter<RoomAddingAdapter.ViewHolder> {
    private List<Object> items;
    private OnItemClickListener listener;
    private OnItemLongClickListener longClickListener;
    private int selectedPosition = 0;
    private Context context;

    public interface OnItemClickListener {
        void onItemClick(Object item);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Object item);
    }

    public RoomAddingAdapter(List<Object> items,
                             OnItemClickListener listener,
                             OnItemLongClickListener longClickListener) {
        this.items = items;
        this.listener = listener;
        this.longClickListener = longClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_room_adding, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Object item = items.get(position);

        if (item instanceof RoomTypeResponse) {
            RoomTypeResponse type = (RoomTypeResponse) item;
            holder.tvName.setText(type.getName());
            if (type.getImageUrl() != null && !type.getImageUrl().isEmpty()) {
                Picasso.get().load(type.getImageUrl()).into(holder.ivRoom);
            }
        } else if (item instanceof CustomRoomTypeResponse) {
            CustomRoomTypeResponse type = (CustomRoomTypeResponse) item;
            holder.tvName.setText(type.getName());
            holder.ivRoom.setImageResource(R.drawable.ic_default_room);
        }

        boolean isSelected = (selectedPosition == position);
        if (isSelected) {
            holder.ivRoom.setBackgroundResource(R.drawable.circle_active);
            holder.tvName.setTextColor(context.getColor(R.color.blue));
        } else {
            holder.ivRoom.setBackgroundResource(R.drawable.circle_non_active);
            holder.tvName.setTextColor(context.getColor(R.color.gray));
        }

        holder.itemView.setOnClickListener(v -> {
            selectedPosition = position;
            listener.onItemClick(item);
            notifyDataSetChanged();
        });

        holder.itemView.setOnLongClickListener(v -> {
            longClickListener.onItemLongClick(item);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivRoom;
        TextView tvName;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRoom = itemView.findViewById(R.id.ivRoom);
            tvName = itemView.findViewById(R.id.tvName);
        }
    }
}