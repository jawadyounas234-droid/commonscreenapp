
package com.example.commonscreenapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ContextMenu;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    TextView cardHome, cardCourses, cardProfile, cardSettings;
    Button btnLogout;

    RecyclerView recyclerViewApps;
    TabLayout tabLayout;

    AppAdapter appAdapter;
    ArrayList<item_app> appList;

    DrawerLayout drawerLayout;
    NavigationView navView;
    MaterialToolbar toolbar;

    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboardactivity);

        // Find Views
        cardHome = findViewById(R.id.cardHome);
        cardCourses = findViewById(R.id.cardCourses);
        cardProfile = findViewById(R.id.cardProfile);
        cardSettings = findViewById(R.id.cardSettings);

        btnLogout = findViewById(R.id.btnLogout);

        recyclerViewApps = findViewById(R.id.recyclerViewApps);
        tabLayout = findViewById(R.id.tabLayout);

        // Navigation Drawer Views
        drawerLayout = findViewById(R.id.drawerLayout);
        navView = findViewById(R.id.navView);
        toolbar = findViewById(R.id.toolbar);

        // Open Navigation Drawer
        toolbar.setNavigationOnClickListener(v -> {
            drawerLayout.openDrawer(navView);
        });

        // Navigation Drawer Menu Clicks
        navView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.menuHome) {

                selectTab(0);

            } else if (id == R.id.menuProfile) {

                selectTab(2);

            } else if (id == R.id.menuAbout) {

                Toast.makeText(this,
                        "Android Common Screen App",
                        Toast.LENGTH_LONG).show();

            } else if (id == R.id.menuLogout) {

                logout();
            }

            drawerLayout.closeDrawer(navView);
            return true;
        });

        // Initialize Data Source
        appList = new ArrayList<>();

        appList.add(new item_app("Home"));
        appList.add(new item_app("Courses"));
        appList.add(new item_app("Profile"));
        appList.add(new item_app("Settings"));
        appList.add(new item_app("Notifications"));

        // Setup RecyclerView
        recyclerViewApps.setLayoutManager(
                new LinearLayoutManager(this)
        );

        appAdapter = new AppAdapter(appList);
        recyclerViewApps.setAdapter(appAdapter);

        // Register Context Menu
        registerForContextMenu(recyclerViewApps);

        // Setup Tab Navigation
        setupTabs();

        // Dashboard Card Clicks
        cardHome.setOnClickListener(v -> selectTab(0));

        cardCourses.setOnClickListener(v -> selectTab(1));

        cardProfile.setOnClickListener(v -> selectTab(2));

        cardSettings.setOnClickListener(v -> selectTab(3));

        // Logout Click
        btnLogout.setOnClickListener(v -> logout());
    }

    // Tab Navigation Function
    private void setupTabs() {

        tabLayout.addTab(tabLayout.newTab().setText("Home"));
        tabLayout.addTab(tabLayout.newTab().setText("Courses"));
        tabLayout.addTab(tabLayout.newTab().setText("Profile"));
        tabLayout.addTab(tabLayout.newTab().setText("Settings"));
        tabLayout.addTab(tabLayout.newTab().setText("Notifications"));

        tabLayout.addOnTabSelectedListener(
                new TabLayout.OnTabSelectedListener() {

                    @Override
                    public void onTabSelected(TabLayout.Tab tab) {

                        int position = tab.getPosition();

                        switch (position) {

                            case 0:
                                Toast.makeText(
                                        DashboardActivity.this,
                                        "Home Selected",
                                        Toast.LENGTH_SHORT
                                ).show();
                                break;

                            case 1:
                                Toast.makeText(
                                        DashboardActivity.this,
                                        "Courses Selected",
                                        Toast.LENGTH_SHORT
                                ).show();
                                break;

                            case 2:
                                startActivity(new Intent(
                                        DashboardActivity.this,
                                        ProfileActivity.class
                                ));
                                break;

                            case 3:
                                Toast.makeText(
                                        DashboardActivity.this,
                                        "Settings Selected",
                                        Toast.LENGTH_SHORT
                                ).show();
                                break;

                            case 4:
                                Toast.makeText(
                                        DashboardActivity.this,
                                        "Notifications Selected",
                                        Toast.LENGTH_SHORT
                                ).show();
                                break;
                        }
                    }

                    @Override
                    public void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override
                    public void onTabReselected(TabLayout.Tab tab) {
                    }
                });
    }

    // Select Tab Function
    private void selectTab(int position) {
        tabLayout.selectTab(tabLayout.getTabAt(position));
    }

    // Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.option_menu, menu);
        return true;
    }

    // Handle Options Menu Clicks
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuHome) {

            selectTab(0);
            return true;

        } else if (id == R.id.menuProfile) {

            selectTab(2);
            return true;

        } else if (id == R.id.menuAbout) {

            Toast.makeText(
                    this,
                    "Android Common Screen App",
                    Toast.LENGTH_LONG
            ).show();

            return true;

        } else if (id == R.id.menuLogout) {

            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Context Menu Creation
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        Object tag = v.getTag();

        if (!(tag instanceof Integer)) {
            return;
        }

        selectedPosition = (Integer) tag;

        menu.setHeaderTitle("Choose Action");

        menu.add(0, 101, 0, "Edit");
        menu.add(0, 102, 1, "Delete");
    }

    // Handle Context Menu Clicks
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if (selectedPosition < 0 ||
                selectedPosition >= appList.size()) {

            return super.onContextItemSelected(item);
        }

        if (item.getItemId() == 102) {

            appList.remove(selectedPosition);
            appAdapter.notifyItemRemoved(selectedPosition);

            Toast.makeText(
                    this,
                    "Item Deleted Successfully",
                    Toast.LENGTH_SHORT
            ).show();

            selectedPosition = -1;
            return true;
        }

        if (item.getItemId() == 101) {

            Toast.makeText(
                    this,
                    "Edit Selected",
                    Toast.LENGTH_SHORT
            ).show();

            selectedPosition = -1;
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Logout Function
    private void logout() {

        Intent intent = new Intent(
                DashboardActivity.this,
                LoginActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_CLEAR_TOP |
                        Intent.FLAG_ACTIVITY_NEW_TASK
        );

        startActivity(intent);
        finish();
    }
}
