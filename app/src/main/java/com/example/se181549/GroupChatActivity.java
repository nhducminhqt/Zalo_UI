package com.example.se181549;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class GroupChatActivity extends AppCompatActivity {

    private RecyclerView recyclerViewMessages;
    private MessageAdapter messageAdapter;
    private List<Message> messageList;
    private EditText editMessage;
    private ImageButton btnSend;
    private Group currentGroup;
    private TextView tvGroupInfo;
    private ImageView ivChatBackground;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_group_chat);

        // Get group from intent
        currentGroup = (Group) getIntent().getSerializableExtra("group");
        if (currentGroup == null) {
            finish();
            return;
        }

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(currentGroup.getName());
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize views
        recyclerViewMessages = findViewById(R.id.recyclerViewMessages);
        editMessage = findViewById(R.id.editMessage);
        btnSend = findViewById(R.id.btnSend);
        tvGroupInfo = findViewById(R.id.tvGroupInfo);
        ivChatBackground = findViewById(R.id.ivChatBackground);

        // Show group info
        tvGroupInfo.setText(currentGroup.getMemberCount() + " thành viên");

        // Load chat background if exists
        loadChatBackground();

        // Click on group info to view members
        tvGroupInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGroupMembers();
            }
        });

        // Setup RecyclerView
        recyclerViewMessages.setLayoutManager(new LinearLayoutManager(this));
        
        // Load messages from MessageManager
        messageList = MessageManager.getInstance(this).getMessagesForGroup(currentGroup.getId());
        
        messageAdapter = new MessageAdapter(this, messageList);
        recyclerViewMessages.setAdapter(messageAdapter);

        // Scroll to bottom
        if (messageList.size() > 0) {
            recyclerViewMessages.scrollToPosition(messageList.size() - 1);
        }

        // Send button click
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload group info in case name or avatar changed
        Group updatedGroup = GroupManager.getInstance(this).getGroupById(currentGroup.getId());
        if (updatedGroup == null) {
            // Group was deleted
            Toast.makeText(this, "Nhóm đã bị xóa", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        // Update currentGroup and UI
        currentGroup = updatedGroup;
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(currentGroup.getName());
        }
        tvGroupInfo.setText(currentGroup.getMemberCount() + " thành viên");
        
        // Reload background in case it was changed
        loadChatBackground();
    }

    private void loadChatBackground() {
        String backgroundUri = ChatBackgroundManager.getInstance().getChatBackground(currentGroup.getId());
        if (backgroundUri != null) {
            try {
                ivChatBackground.setImageURI(Uri.parse(backgroundUri));
                ivChatBackground.setVisibility(View.VISIBLE);
            } catch (Exception e) {
                ivChatBackground.setVisibility(View.GONE);
            }
        } else {
            ivChatBackground.setVisibility(View.GONE);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_group_chat, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.action_view_members) {
            openGroupMembers();
            return true;
        } else if (id == R.id.action_group_settings) {
            openGroupSettings();
            return true;
        } else if (id == R.id.action_group_info) {
            showGroupInfo();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void openGroupSettings() {
        Intent intent = new Intent(GroupChatActivity.this, GroupSettingsActivity.class);
        intent.putExtra("group", currentGroup);
        startActivity(intent);
    }

    private void openGroupMembers() {
        Intent intent = new Intent(GroupChatActivity.this, GroupMembersActivity.class);
        intent.putExtra("group", currentGroup);
        startActivity(intent);
    }

    private void showGroupInfo() {
        String info = "Tên nhóm: " + currentGroup.getName() + "\n" +
                     "Số thành viên: " + currentGroup.getMemberCount() + "\n" +
                     "ID nhóm: " + currentGroup.getId();
        Toast.makeText(this, info, Toast.LENGTH_LONG).show();
    }

    private void sendMessage() {
        String messageContent = editMessage.getText().toString().trim();
        
        if (messageContent.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập tin nhắn", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create new message with groupId
        Message newMessage = new Message(
            String.valueOf(System.currentTimeMillis()),
            currentGroup.getId(),
            messageContent,
            "Bạn",
            "current_user",
            System.currentTimeMillis()
        );
        newMessage.setType(Message.TYPE_SENT);

        // Add to MessageManager (this will also update the group's last message)
        MessageManager.getInstance(this).addMessage(currentGroup.getId(), newMessage);

        // Add to local list and notify adapter
        messageList.add(newMessage);
        messageAdapter.notifyItemInserted(messageList.size() - 1);
        recyclerViewMessages.scrollToPosition(messageList.size() - 1);

        // Clear input
        editMessage.setText("");
    }
}
