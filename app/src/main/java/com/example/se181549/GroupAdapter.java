package com.example.se181549;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class GroupAdapter extends RecyclerView.Adapter<GroupAdapter.GroupViewHolder> {

    private Context context;
    private List<Group> groupList;
    private OnGroupClickListener listener;

    public interface OnGroupClickListener {
        void onGroupClick(Group group);
    }

    public GroupAdapter(Context context, List<Group> groupList) {
        this.context = context;
        this.groupList = groupList;
    }

    public void setOnGroupClickListener(OnGroupClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public GroupViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_group, parent, false);
        return new GroupViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GroupViewHolder holder, int position) {
        Group group = groupList.get(position);
        
        holder.tvGroupName.setText(group.getName());
        holder.tvLastMessage.setText(group.getLastMessage());
        holder.tvMessageTime.setText(formatTime(group.getLastMessageTime()));
        
        // Show member count
        holder.tvMemberCount.setText(group.getMemberCount() + " thành viên");
        
        // Show first letter as avatar
        String firstLetter = group.getName().substring(0, 1).toUpperCase();
        holder.tvGroupAvatar.setText(firstLetter);
        
        // Show unread count badge
        if (group.getUnreadCount() > 0) {
            holder.tvUnreadCount.setVisibility(View.VISIBLE);
            holder.tvUnreadCount.setText(String.valueOf(group.getUnreadCount()));
        } else {
            holder.tvUnreadCount.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onGroupClick(group);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return groupList.size();
    }

    private String formatTime(long timestamp) {
        long now = System.currentTimeMillis();
        long diff = now - timestamp;
        
        // If today, show time
        if (diff < 24 * 60 * 60 * 1000) {
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
            return sdf.format(new Date(timestamp));
        }
        
        // If within a week, show day
        if (diff < 7 * 24 * 60 * 60 * 1000) {
            long days = diff / (24 * 60 * 60 * 1000);
            return days + " ngày";
        }
        
        // Otherwise show date
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }

    public static class GroupViewHolder extends RecyclerView.ViewHolder {
        TextView tvGroupAvatar;
        TextView tvGroupName;
        TextView tvLastMessage;
        TextView tvMessageTime;
        TextView tvMemberCount;
        TextView tvUnreadCount;

        public GroupViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGroupAvatar = itemView.findViewById(R.id.tvGroupAvatar);
            tvGroupName = itemView.findViewById(R.id.tvGroupName);
            tvLastMessage = itemView.findViewById(R.id.tvLastMessage);
            tvMessageTime = itemView.findViewById(R.id.tvMessageTime);
            tvMemberCount = itemView.findViewById(R.id.tvMemberCount);
            tvUnreadCount = itemView.findViewById(R.id.tvUnreadCount);
        }
    }
}
