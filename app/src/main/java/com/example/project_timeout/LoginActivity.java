package com.example.project_timeout;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/**
 * Activity responsible for logging an existing user
 * into the application using Firebase Authentication.
 */
public class LoginActivity extends AppCompatActivity {

    // UI components
    Button btnLogin;
    TextView tvEnterSignup;
    EditText etLoginGmail, etLoginPassword;

    Switch remembermeswitch;

    SharedPreferences sharedPreferences;


    // Stores the user's login input
    String gmail, password;

    // Utility class responsible for validating user input
    ValidateInput validateInput;

    // Firebase Authentication instance
    FirebaseAuth auth;

    /**
     * Called when the Activity is created.
     * Initializes the layout and UI components.
     *
     * @param savedInstanceState saved Activity state, if available
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        InitComponent();
    }

    /**
     * Initializes UI components and sets their click listeners.
     */
    private void InitComponent() {
        btnLogin = findViewById(R.id.Loginbtn2);
        tvEnterSignup = findViewById(R.id.enterSignUp);
        etLoginGmail = findViewById(R.id.etLoginGmail);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        remembermeswitch = findViewById(R.id.remembermeswitch);
        sharedPreferences = getSharedPreferences("settings",MODE_PRIVATE);

        LoadSavedCredentials();


        // Initialize the input validation utility
        validateInput = new ValidateInput(this);

        // Initialize Firebase Authentication
        auth = FirebaseAuth.getInstance();

        // Navigate to the signup screen
        tvEnterSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enterSignupIntent();
            }
        });

        // Start the login process
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleLoginButton();
            }
        });

        remembermeswitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // Green when enabled
                    remembermeswitch.setThumbTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.GREEN));
                        }
                else {
                    // Gray when disabled
                    remembermeswitch.setThumbTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.GRAY));
                    clearCredentials();
                }
            }
        });
    }

    private void LoadSavedCredentials() {
        boolean isRemembered = sharedPreferences.getBoolean("remember_me", false);
        if (isRemembered) {
            String savedEmail = sharedPreferences.getString("email", "");
            String savedPassword = sharedPreferences.getString("password", "");
            etLoginGmail.setText(savedEmail);
            etLoginPassword.setText(savedPassword);
            remembermeswitch.setChecked(true);
        } else {
            etLoginGmail.setText("");
            etLoginPassword.setText("");

            remembermeswitch.setChecked(false);
        }
        if (remembermeswitch.isChecked()) {
            remembermeswitch.setThumbTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.GREEN));
        } else {
            remembermeswitch.setThumbTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.GRAY));
        }
    }
    private void saveCredentials(String email, String password) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("remember_me", true);
        editor.putString("email", email);
        editor.putString("password", password);
        editor.apply();
    }

    // 🧹 Clear credentials
    private void clearCredentials() {
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putBoolean("remember_me", false);
        editor.remove("email");
        editor.remove("password");

        editor.apply();
    }
    private void enterSignupIntent() {
        Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
        startActivity(intent);
    }

    private void handleLoginButton() {

        // Get the values entered by the user
        gmail = etLoginGmail.getText().toString().trim();
        password = etLoginPassword.getText().toString();

        // Check whether the email and password are valid
        if (validateInput.checkIfEmailIsValid(gmail) && validateInput.checkIfPasswordIsValid(password)) {

            // Attempt to log in using Firebase
            auth.signInWithEmailAndPassword(gmail, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {

                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {

                            // Check whether the login was successful
                            if (task.isSuccessful()) {

                                // Save credentials if Remember Me is enabled
                                if (remembermeswitch.isChecked()) {saveCredentials(gmail, password);}
                                else {clearCredentials();}
                                // Get the currently logged-in user
                                FirebaseUser user = auth.getCurrentUser();

                                // Display a success message
                                Toast.makeText(LoginActivity.this, "Logged successfully" + (user != null ? " for user " + user.getEmail() : ""), Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                                startActivity(intent);

                            } else {

                                // Display the login error
                                String errorMessage = task.getException() != null ? task.getException().getMessage() : "Unknown error";

                                Toast.makeText(LoginActivity.this, "Login failed: " + errorMessage, Toast.LENGTH_LONG).show();
                            }
                        }
                    });

        } else {

            // Display an error if the input is invalid
            Toast.makeText(LoginActivity.this, "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }}
