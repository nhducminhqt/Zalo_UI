package com.example.se181549;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class GroupListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewGroups;
    private GroupAdapter groupAdapter;
    private List<Group> groupList;
    private FloatingActionButton fabCreateGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_group_list);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Tin nhắn");
        }

        // Initialize views
        recyclerViewGroups = findViewById(R.id.recyclerViewGroups);
        fabCreateGroup = findViewById(R.id.fabCreateGroup);

        // Setup RecyclerView
        recyclerViewGroups.setLayoutManager(new LinearLayoutManager(this));

        // Get groups from GroupManager
        groupList = GroupManager.getInstance(this).getGroupList();

        // Setup adapter
        groupAdapter = new GroupAdapter(this, groupList);
        groupAdapter.setOnGroupClickListener(new GroupAdapter.OnGroupClickListener() {
            @Override
            public void onGroupClick(Group group) {
                openGroupChat(group);
            }
        });
        recyclerViewGroups.setAdapter(groupAdapter);

        // FAB to create new group
        fabCreateGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GroupListActivity.this, ContactsActivity.class);
                startActivity(intent);
            }
        });
    }

    private void openGroupChat(Group group) {
        Intent intent = new Intent(GroupListActivity.this, GroupChatActivity.class);
        intent.putExtra("group", group);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the list when returning to this activity
        // Reload from database to reflect any changes (edit/delete)
        groupList.clear();
        groupList.addAll(GroupManager.getInstance(this).getGroupList());
        if (groupAdapter != null) {
            groupAdapter.notifyDataSetChanged();
        }
    }
}
