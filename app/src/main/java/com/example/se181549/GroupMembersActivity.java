    package com.example.se181549;

    import android.os.Bundle;
    import android.view.MenuItem;

    import androidx.appcompat.app.AppCompatActivity;
    import androidx.appcompat.widget.Toolbar;
    import androidx.recyclerview.widget.LinearLayoutManager;
    import androidx.recyclerview.widget.RecyclerView;

    import java.util.ArrayList;
    import java.util.List;

    public class GroupMembersActivity extends AppCompatActivity {

        private RecyclerView recyclerViewMembers;
        private ContactAdapter contactAdapter;
        private List<Contact> memberList;
        private Group currentGroup;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_group_members);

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
                getSupportActionBar().setTitle("Thành viên nhóm");
                getSupportActionBar().setSubtitle(currentGroup.getName());
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }

            // Initialize views
            recyclerViewMembers = findViewById(R.id.recyclerViewMembers);

            // Setup RecyclerView
            recyclerViewMembers.setLayoutManager(new LinearLayoutManager(this));

            // Get members from group
            memberList = currentGroup.getMembers();
            if (memberList == null) {
                memberList = new ArrayList<>();
            }

            // Setup adapter (not in selection mode)
            contactAdapter = new ContactAdapter(this, memberList, false);
            recyclerViewMembers.setAdapter(contactAdapter);
        }

        @Override
        public boolean onOptionsItemSelected(MenuItem item) {
            if (item.getItemId() == android.R.id.home) {
                finish();
                return true;
            }
            return super.onOptionsItemSelected(item);
        }
    }
