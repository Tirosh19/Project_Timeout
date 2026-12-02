package com.example.project_timeout;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class ActivitiesFragment extends Fragment {


    FirebaseAuth auth;

    TextView tvUserName;
    Button movieBtn, gamesBtn, foodBtn, sportBtn;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        auth = FirebaseAuth.getInstance();

        View view = inflater.inflate(R.layout.fragment_activities, container, false);

        tvUserName = view.findViewById(R.id.tv_hello_Name);

        movieBtn = view.findViewById(R.id.BtnMovies);
        gamesBtn = view.findViewById(R.id.BtnGames);
        foodBtn = view.findViewById(R.id.BtnFood);
        sportBtn = view.findViewById(R.id.BtnSport);

        getUserFromFirebase();

        movieBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadFragment(new MoviesFragment());
            }
        });
        gamesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadFragment(new GamesFragment());
            }
        });
        sportBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadFragment(new SportFragment());
            }
        });
        foodBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadFragment(new FoodFragment());
            }
        });
        return view;
    }

    private void getUserFromFirebase() {
        // Get the current user who signed in
        FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();

        //Check if user is logged-in user
        if (firebaseUser == null)
        {
            Toast.makeText(getActivity(), "No User is signed-in", Toast.LENGTH_SHORT).show();
        }

        //get the user unique ID from firebase
        String userId = firebaseUser.getUid();

        //build a reference to path: "root/user/"<userId>" in the Real_time database
        DatabaseReference userRef = FirebaseDatabase.getInstance().getReference().child("users").child(userId);

        //read the user data once
        userRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                //check if a user record exist at this location
                if (snapshot.exists())
                {
                    //converts the snapshot data into a user object
                    User user = snapshot.getValue(User.class);

                    if (user != null)
                    {
                        //Here we can use the User object
                        tvUserName.setText("Hello, " + user.getName());
                    }
                    else
                    {
                        //Snapshot exists but failed to convert to User object
                        Toast.makeText(getActivity(), "User data is null", Toast.LENGTH_SHORT).show();
                    }
                }
                else
                {
                    Toast.makeText(getActivity(), "User not found in firebase", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
    private void loadFragment(Fragment fragment) {
        // Get the manager responsible for handling the activity's fragments
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();

        // Start a new transaction (a group of fragment changes)
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // Remove the current fragment from the container and put the new one in its place
        transaction.replace(R.id.fragmentContainer, fragment);

        // Apply the changes
        transaction.commit();
    }
}