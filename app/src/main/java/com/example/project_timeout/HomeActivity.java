package com.example.project_timeout;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Get a reference to the bottom navigation bar from the layout
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);

        // Show the Home fragment by default when the app starts
        loadFragment(new ActivitiesFragment());

        auth = FirebaseAuth.getInstance();

        // Listen for clicks on the items of the bottom navigation bar
        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
         @Override
         public boolean onNavigationItemSelected(@NonNull MenuItem item) {
              // Will hold the fragment that should be displayed
              Fragment selectedFragment = null;

              // Get the ID of the item that was tapped
              int itemId = item.getItemId();

              // Choose which fragment to create according to the tapped item
              if (itemId == R.id.item_activities_fragment) {selectedFragment = new ActivitiesFragment();}
              else if (itemId == R.id.item_settings_fragment) {selectedFragment = new SettingsFragment();}
              else if (itemId == R.id.item_logout)
              {
                  showLogoutDialog();
              }
              // Display the chosen fragment (only if a matching item was found)
              if (selectedFragment != null)
              {
                 loadFragment(selectedFragment);
              }

             // Returning true tells the system to highlight the selected item
             return true;
         }
        });
    }

    private void showLogoutDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(HomeActivity.this);

        builder.setMessage("Are you sure you want to logout?").setPositiveButton("Yes, Logout", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                auth.signOut();

                Intent mainActivity = new Intent(HomeActivity.this, MainActivity.class);
                startActivity(mainActivity);
            }
        }).setNegativeButton("no!", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();

    }

    private void loadFragment(Fragment fragment) {
        // Get the manager responsible for handling the activity's fragments
        FragmentManager fragmentManager = getSupportFragmentManager();

        // Start a new transaction (a group of fragment changes)
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // Remove the current fragment from the container and put the new one in its place
        transaction.replace(R.id.fragmentContainer, fragment);

        // Apply the changes
        transaction.commit();
    }
}