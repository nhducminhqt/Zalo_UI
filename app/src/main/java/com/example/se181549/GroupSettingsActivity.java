package com.example.se181549;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

public class GroupSettingsActivity extends AppCompatActivity {

    private static final int REQUEST_AVATAR = 1;
    private static final int REQUEST_BACKGROUND = 2;
    
    private Group currentGroup;
    private ImageView ivGroupAvatar;
    private TextView tvGroupName;
    private TextView tvMemberCount;
    private CardView cardViewMembers;
    private CardView cardChangeAvatar;
    private CardView cardChangeChatBackground;
    private CardView cardEditGroupName;
    private CardView cardDeleteGroup;
    
    // ActivityResultLauncher cho việc chọn ảnh đại diện
    private ActivityResultLauncher<Intent> avatarPickerLauncher;
    
    // ActivityResultLauncher cho việc chọn ảnh nền chat
    private ActivityResultLauncher<Intent> backgroundPickerLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_group_settings);

        // Initialize ActivityResultLaunchers
        initializeImagePickers();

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
            getSupportActionBar().setTitle("Cài đặt nhóm");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize views
        ivGroupAvatar = findViewById(R.id.ivGroupAvatar);
        tvGroupName = findViewById(R.id.tvGroupName);
        tvMemberCount = findViewById(R.id.tvMemberCount);
        cardViewMembers = findViewById(R.id.cardViewMembers);
        cardChangeAvatar = findViewById(R.id.cardChangeAvatar);
        cardChangeChatBackground = findViewById(R.id.cardChangeChatBackground);
        cardEditGroupName = findViewById(R.id.cardEditGroupName);
        cardDeleteGroup = findViewById(R.id.cardDeleteGroup);

        // Display group info
        tvGroupName.setText(currentGroup.getName());
        tvMemberCount.setText(currentGroup.getMemberCount() + " thành viên");

        // Set avatar placeholder
        String firstLetter = currentGroup.getName().substring(0, 1).toUpperCase();
        TextView tvAvatarLetter = findViewById(R.id.tvAvatarLetter);
        tvAvatarLetter.setText(firstLetter);

        // View members
        cardViewMembers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGroupMembers();
            }
        });

        // Change avatar
        cardChangeAvatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeGroupAvatar();
            }
        });

        // Change chat background
        cardChangeChatBackground.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeChatBackground();
            }
        });

        // Click on avatar to change
        ivGroupAvatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeGroupAvatar();
            }
        });

        // Edit group name
        cardEditGroupName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showEditGroupNameDialog();
            }
        });

        // Delete group
        cardDeleteGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteGroupConfirmation();
            }
        });
    }

    private void initializeImagePickers() {
        // Launcher cho ảnh đại diện
        avatarPickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri selectedImageUri = result.getData().getData();
                    if (selectedImageUri != null) {
                        // Hiển thị ảnh đã chọn
                        ivGroupAvatar.setImageURI(selectedImageUri);
                        ivGroupAvatar.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        
                        // Ẩn chữ cái
                        TextView tvAvatarLetter = findViewById(R.id.tvAvatarLetter);
                        tvAvatarLetter.setVisibility(View.GONE);
                        
                        // Lưu avatar vào database
                        GroupManager.getInstance(GroupSettingsActivity.this)
                            .updateGroupAvatar(currentGroup.getId(), selectedImageUri.toString());
                        currentGroup.setAvatarUrl(selectedImageUri.toString());
                        
                        Toast.makeText(this, "Đã cập nhật ảnh đại diện", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        );
        
        // Launcher cho ảnh nền chat
        backgroundPickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri selectedImageUri = result.getData().getData();
                    if (selectedImageUri != null) {
                        // Lưu URI ảnh nền để sử dụng trong GroupChatActivity
                        ChatBackgroundManager.getInstance().setChatBackground(currentGroup.getId(), selectedImageUri.toString());
                        
                        Toast.makeText(this, "Đã cập nhật ảnh nền chat", Toast.LENGTH_SHORT).show();
                        
                        // Trong app thực tế, bạn sẽ lưu URI này vào database
                    }
                }
            }
        );
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void openGroupMembers() {
        Intent intent = new Intent(GroupSettingsActivity.this, GroupMembersActivity.class);
        intent.putExtra("group", currentGroup);
        startActivity(intent);
    }

    private void changeGroupAvatar() {
        // Mở thư viện ảnh để chọn ảnh đại diện
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        avatarPickerLauncher.launch(intent);
    }

    private void changeChatBackground() {
        // Mở thư viện ảnh để chọn ảnh nền chat
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        backgroundPickerLauncher.launch(intent);
    }

    private void showEditGroupNameDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Đổi tên nhóm");
        
        // Create EditText
        final EditText input = new EditText(this);
        input.setText(currentGroup.getName());
        input.setSelection(input.getText().length());
        input.setPadding(50, 30, 50, 30);
        builder.setView(input);
        
        builder.setPositiveButton("Lưu", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newName = input.getText().toString().trim();
                if (newName.isEmpty()) {
                    Toast.makeText(GroupSettingsActivity.this, 
                        "Tên nhóm không được để trống", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                // Update in database
                GroupManager.getInstance(GroupSettingsActivity.this)
                    .updateGroupName(currentGroup.getId(), newName);
                
                // Update UI
                currentGroup.setName(newName);
                tvGroupName.setText(newName);
                
                // Update avatar letter
                String firstLetter = newName.substring(0, 1).toUpperCase();
                TextView tvAvatarLetter = findViewById(R.id.tvAvatarLetter);
                tvAvatarLetter.setText(firstLetter);
                
                Toast.makeText(GroupSettingsActivity.this, 
                    "Đã cập nhật tên nhóm", Toast.LENGTH_SHORT).show();
            }
        });
        
        builder.setNegativeButton("Hủy", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        
        builder.show();
    }

    private void showDeleteGroupConfirmation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Xóa nhóm");
        builder.setMessage("Bạn có chắc chắn muốn xóa nhóm \"" + currentGroup.getName() + 
            "\"? Tất cả tin nhắn sẽ bị xóa vĩnh viễn.");
        
        builder.setPositiveButton("Xóa", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Delete group from database
                GroupManager.getInstance(GroupSettingsActivity.this)
                    .deleteGroup(currentGroup.getId());
                
                Toast.makeText(GroupSettingsActivity.this, 
                    "Đã xóa nhóm", Toast.LENGTH_SHORT).show();
                
                // Close all activities and return to group list
                setResult(RESULT_OK);
                finish();
            }
        });
        
        builder.setNegativeButton("Hủy", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        
        // Set red color for delete button
        AlertDialog dialog = builder.create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(0xFFF44336);
    }
}
