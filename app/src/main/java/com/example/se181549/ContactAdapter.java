package com.example.se181549;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private Context context;
    private List<Contact> contactList;
    private boolean isSelectionMode;
    private OnSelectionChangedListener selectionChangedListener;

    public interface OnSelectionChangedListener {
        void onSelectionChanged(int selectedCount);
    }

    public ContactAdapter(Context context, List<Contact> contactList, boolean isSelectionMode) {
        this.context = context;
        this.contactList = contactList;
        this.isSelectionMode = isSelectionMode;
    }

    public void setOnSelectionChangedListener(OnSelectionChangedListener listener) {
        this.selectionChangedListener = listener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contactList.get(position);
        
        holder.tvContactName.setText(contact.getName());
        holder.tvContactPhone.setText(contact.getPhoneNumber());
        
        // Show/hide checkbox based on selection mode
        if (isSelectionMode) {
            holder.checkboxSelect.setVisibility(View.VISIBLE);
            holder.checkboxSelect.setChecked(contact.isSelected());
            
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    contact.setSelected(!contact.isSelected());
                    holder.checkboxSelect.setChecked(contact.isSelected());
                    notifySelectionChanged();
                }
            });
            
            holder.checkboxSelect.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    contact.setSelected(holder.checkboxSelect.isChecked());
                    notifySelectionChanged();
                }
            });
        } else {
            holder.checkboxSelect.setVisibility(View.GONE);
        }

        // Show first letter as avatar placeholder
        String firstLetter = contact.getName().substring(0, 1).toUpperCase();
        holder.tvAvatar.setText(firstLetter);
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    private void notifySelectionChanged() {
        if (selectionChangedListener != null) {
            int selectedCount = 0;
            for (Contact contact : contactList) {
                if (contact.isSelected()) {
                    selectedCount++;
                }
            }
            selectionChangedListener.onSelectionChanged(selectedCount);
        }
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar;
        TextView tvContactName;
        TextView tvContactPhone;
        CheckBox checkboxSelect;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tvAvatar);
            tvContactName = itemView.findViewById(R.id.tvContactName);
            tvContactPhone = itemView.findViewById(R.id.tvContactPhone);
            checkboxSelect = itemView.findViewById(R.id.checkboxSelect);
        }
    }
}
