package com.example.diceroller;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout navDrawer;
    private AppBarConfiguration toolbarConfig;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set up the toolbar
        androidx.appcompat.widget.Toolbar appToolbar = findViewById(R.id.toolbar);
        setSupportActionBar(appToolbar);

        // Initialize navigation components
        navDrawer = findViewById(R.id.drawer_layout);
        NavigationView navMenu = findViewById(R.id.nav_view);

        // Configure drawer toggle
        ActionBarDrawerToggle drawerToggle = new ActionBarDrawerToggle(
                this, navDrawer, appToolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close
        );
        navDrawer.addDrawerListener(drawerToggle);
        drawerToggle.syncState();

        // Retrieve NavHostFragment safely
        NavHostFragment navFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navFragment == null) {
            throw new IllegalStateException("NavHostFragment is missing in activity_main.xml");
        }

        NavController navController = navFragment.getNavController();

        // Define top-level destinations for the drawer
        toolbarConfig = new AppBarConfiguration.Builder(
                R.id.diceFragment, R.id.bmiFragment
        ).setOpenableLayout(navDrawer).build();

        // Connect toolbar, drawer, and navigation controller
        NavigationUI.setupActionBarWithNavController(this, navController, toolbarConfig);
        NavigationUI.setupWithNavController(navMenu, navController);
    }

    // Handle navigation up action
    @Override
    public boolean onSupportNavigateUp() {
        NavHostFragment navFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        NavController navController = navFragment.getNavController();
        return NavigationUI.navigateUp(navController, toolbarConfig) || super.onSupportNavigateUp();
    }

    // Handle menu item clicks
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            if (navDrawer.isDrawerOpen(GravityCompat.START)) {
                navDrawer.closeDrawer(GravityCompat.START);
            } else {
                navDrawer.openDrawer(GravityCompat.START);
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Handle back button press
    @Override
    public void onBackPressed() {
        if (navDrawer.isDrawerOpen(GravityCompat.START)) {
            navDrawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}