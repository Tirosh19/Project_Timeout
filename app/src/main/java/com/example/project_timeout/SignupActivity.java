package com.example.project_timeout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

/**
 * Activity responsible for registering a new user
 * using Firebase Authentication.
 */
public class SignupActivity extends AppCompatActivity {

    // UI components
    TextView tvEnterLogin;
    Button signupBtn;
    EditText etSignupGmail, etSignupPassword, etSignupRePassword, etName, etAge;

    // Stores the user's signup input
    String gmail, password, repassword, name, age;

    // Utility class responsible for validating user input
    ValidateInput validateInput;

    // Firebase Authentication instance
    FirebaseAuth auth;

    /**
     * Called when the Activity is created.
     * Initializes the layout and UI components.
     * @param savedInstanceState saved Activity state, if available
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        initComponent();
    }

    /**
     * Initializes UI components and sets their click listeners.
     */
    private void initComponent() {
        signupBtn = findViewById(R.id.Signupbtn2);
        tvEnterLogin = findViewById(R.id.EnterLogin);
        etSignupGmail = findViewById(R.id.etSignupGmail);
        etSignupPassword = findViewById(R.id.etSignupPassword);
        etSignupRePassword = findViewById(R.id.etSignupRePassword);
        etAge = findViewById(R.id.etAge);
        etName = findViewById(R.id.etName);

        // Initialize the input validation utility
        validateInput = new ValidateInput(this);

        // Navigate to the login screen
        tvEnterLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enterLoginIntent();
            }
        });

        // Start the signup process
        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleSignup();
            }
        });

        // Initialize Firebase Authentication
        auth = FirebaseAuth.getInstance();
    }

    /**
     * Opens the LoginActivity.
     * Used when the user already has an account.
     */
    private void enterLoginIntent() {
        Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
        startActivity(intent);
    }

    /**
     * Handles the signup process.
     * Checks whether the input is valid and whether
     * both passwords match before creating a Firebase user.
     */
    private void handleSignup() {
        // Get the values entered by the user
        gmail = etSignupGmail.getText().toString();
        password = etSignupPassword.getText().toString();
        repassword = etSignupRePassword.getText().toString();
        name = etName.getText().toString();
        age = etAge.getText().toString();

        // Check whether the email and password are valid
        if (validateInput.checkIfEmailIsValid(gmail) && validateInput.checkIfPasswordIsValid(password)) {
            // Check whether both passwords are identical
            if (password.equals(repassword)) {
                /*
                 * Create a new Firebase user using the email and password.
                 * Firebase performs this operation asynchronously.
                 */
                auth.createUserWithEmailAndPassword(gmail, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {

                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {

                                // Check whether the signup was successful
                                if (task.isSuccessful())
                                {
                                    User user = new User(name,Integer.parseInt(age));
                                    putUserInFireBase(user);
                                    // Notify the user that signup was successful
                                    Toast.makeText(getApplicationContext(), "Signup successfully for user ", Toast.LENGTH_SHORT).show();


                                }
                                else
                                {
                                    // Notify the user that signup failed
                                    Toast.makeText(getApplicationContext(), "Signup failed with error " + task.getException(), Toast.LENGTH_SHORT).show();
                                }
                            }
                });

            }
            else
            {
                // Passwords do not match
                Toast.makeText(getApplicationContext(), "Passwords don't match, please try again", Toast.LENGTH_SHORT).show();
            }

        }
        else
        {
            // Email or password is invalid
            Toast.makeText(getApplicationContext(), "Inputs are invalid, please try again", Toast.LENGTH_SHORT).show();
        }
    }

    private void putUserInFireBase(User user) {
        FirebaseDatabase firebaseDatabase= FirebaseDatabase.getInstance();

        FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();

        DatabaseReference rootReference = firebaseDatabase.getReference();

        DatabaseReference usersReference = rootReference.child("users");

        DatabaseReference userReference = usersReference.child(firebaseUser.getUid());

        userReference.setValue(user).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
             if (task.isSuccessful())
             {
                 Toast.makeText(SignupActivity.this,"User added successfully",Toast.LENGTH_SHORT).show();
             }
             else
             {
                 Toast.makeText(SignupActivity.this,"Failed to add user",Toast.LENGTH_SHORT).show();
             }
            }
        });
    }
}