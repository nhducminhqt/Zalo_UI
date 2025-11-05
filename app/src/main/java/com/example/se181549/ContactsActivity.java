package com.example.se181549;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ContactsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ContactAdapter contactAdapter;
    private List<Contact> contactList;
    private FloatingActionButton fabMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Danh bạ");
        }

        // Initialize views
        recyclerView = findViewById(R.id.recyclerViewContacts);
        fabMenu = findViewById(R.id.fabMenu);

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        // Load sample contacts
        loadSampleContacts();
        
        // Setup adapter
        contactAdapter = new ContactAdapter(this, contactList, false);
        recyclerView.setAdapter(contactAdapter);

        // Setup FAB menu button
        fabMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPopupMenu(v);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_contacts, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_create_group) {
            openCreateGroupActivity();
            return true;
        } else if (id == R.id.action_more) {
            // Show popup menu when clicking more option
            View menuView = findViewById(R.id.action_more);
            if (menuView != null) {
                showPopupMenu(menuView);
            }
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void showPopupMenu(View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.popup_menu_contacts, popupMenu.getMenu());
        
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int id = item.getItemId();
                
                if (id == R.id.popup_create_group) {
                    openCreateGroupActivity();
                    return true;
                } else if (id == R.id.popup_add_contact) {
                    Toast.makeText(ContactsActivity.this, "Thêm liên hệ", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (id == R.id.popup_scan_qr) {
                    Toast.makeText(ContactsActivity.this, "Quét mã QR", Toast.LENGTH_SHORT).show();
                    return true;
                }
                
                return false;
            }
        });
        
        popupMenu.show();
    }

    private void openCreateGroupActivity() {
        Intent intent = new Intent(ContactsActivity.this, GroupCreateActivity.class);
        intent.putExtra("contacts", new ArrayList<>(contactList));
        startActivity(intent);
    }

    private void loadSampleContacts() {
        contactList = new ArrayList<>();
        
        // Add sample contacts
        contactList.add(new Contact("1", "Nguyễn Văn A", "0901234567"));
        contactList.add(new Contact("2", "Trần Thị B", "0912345678"));
        contactList.add(new Contact("3", "Lê Văn C", "0923456789"));
        contactList.add(new Contact("4", "Phạm Thị D", "0934567890"));
        contactList.add(new Contact("5", "Hoàng Văn E", "0945678901"));
        contactList.add(new Contact("6", "Vũ Thị F", "0956789012"));
        contactList.add(new Contact("7", "Đỗ Văn G", "0967890123"));
        contactList.add(new Contact("8", "Bùi Thị H", "0978901234"));
        contactList.add(new Contact("9", "Đinh Văn I", "0989012345"));
        contactList.add(new Contact("10", "Mai Thị K", "0990123456"));
    }
}
