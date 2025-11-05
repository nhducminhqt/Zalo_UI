package com.example.se181549;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class GroupCreateActivity extends AppCompatActivity {

    private RecyclerView recyclerViewSelectContacts;
    private ContactAdapter contactAdapter;
    private List<Contact> contactList;
    private EditText editGroupName;
    private Button btnCreateGroup;
    private TextView tvSelectedCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_group_create);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Tạo nhóm");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize views
        recyclerViewSelectContacts = findViewById(R.id.recyclerViewSelectContacts);
        editGroupName = findViewById(R.id.editGroupName);
        btnCreateGroup = findViewById(R.id.btnCreateGroup);
        tvSelectedCount = findViewById(R.id.tvSelectedCount);

        // Setup RecyclerView
        recyclerViewSelectContacts.setLayoutManager(new LinearLayoutManager(this));

        // Get contacts from intent
        ArrayList<Contact> receivedContacts = (ArrayList<Contact>) getIntent().getSerializableExtra("contacts");
        if (receivedContacts != null) {
            contactList = new ArrayList<>(receivedContacts);
        } else {
            contactList = new ArrayList<>();
        }

        // Setup adapter with selection mode
        contactAdapter = new ContactAdapter(this, contactList, true);
        contactAdapter.setOnSelectionChangedListener(new ContactAdapter.OnSelectionChangedListener() {
            @Override
            public void onSelectionChanged(int selectedCount) {
                updateSelectedCount(selectedCount);
            }
        });
        recyclerViewSelectContacts.setAdapter(contactAdapter);

        // Setup create button
        btnCreateGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createGroup();
            }
        });

        updateSelectedCount(0);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void updateSelectedCount(int count) {
        tvSelectedCount.setText("Đã chọn: " + count + " thành viên");
        btnCreateGroup.setEnabled(count > 0);
    }

    private void createGroup() {
        String groupName = editGroupName.getText().toString().trim();
        
        // Get selected contacts
        List<Contact> selectedContacts = new ArrayList<>();
        for (Contact contact : contactList) {
            if (contact.isSelected()) {
                selectedContacts.add(contact);
            }
        }

        if (selectedContacts.isEmpty()) {
            Toast.makeText(this, "Vui lòng chọn ít nhất 1 thành viên", Toast.LENGTH_SHORT).show();
            return;
        }

        if (groupName.isEmpty()) {
            groupName = "Nhóm " + generateGroupName(selectedContacts);
        }

        // Create new group
        Group newGroup = new Group(
            String.valueOf(System.currentTimeMillis()),
            groupName,
            selectedContacts
        );
        newGroup.setLastMessage("Nhóm vừa được tạo");
        newGroup.setLastMessageTime(System.currentTimeMillis());

        // Add to GroupManager
        GroupManager.getInstance(this).addGroup(newGroup);

        // Show success message
        Toast.makeText(this, "Đã tạo nhóm: " + groupName, Toast.LENGTH_SHORT).show();

        // Open chat for new group
        Intent intent = new Intent(GroupCreateActivity.this, GroupChatActivity.class);
        intent.putExtra("group", newGroup);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);

        // Finish this activity
        finish();
    }

    private String generateGroupName(List<Contact> contacts) {
        if (contacts.isEmpty()) return "";
        
        StringBuilder names = new StringBuilder();
        int maxNames = Math.min(3, contacts.size());
        
        for (int i = 0; i < maxNames; i++) {
            names.append(contacts.get(i).getName());
            if (i < maxNames - 1) {
                names.append(", ");
            }
        }
        
        if (contacts.size() > 3) {
            names.append("...");
        }
        
        return names.toString();
    }
}
