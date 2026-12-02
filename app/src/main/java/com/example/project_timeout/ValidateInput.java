package com.example.project_timeout;

import android.content.Context;
import android.util.Patterns;
import android.widget.Toast;

public class ValidateInput {

    // Context used to display Toast messages to the user
    Context context;


    ValidateInput(Context context){
        this.context = context;
    }

    /**
     * Checks whether the given email is valid.
     * A valid email must not be empty and must match a standard email pattern.
     * @param email the email string entered by the user
     * @return true if the email is valid, false otherwise
     */
    boolean checkIfEmailIsValid(String email){

        // check if email was set
        if (email.isEmpty()){
            // email field is empty - notify the user
            Toast.makeText(context, "Please enter your email", Toast.LENGTH_SHORT).show();
            return false;
        }
        // check if email is in the correct format
        else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            // email does not match a valid email pattern - notify the user
            Toast.makeText(context, "Please enter a valid email", Toast.LENGTH_SHORT).show();
            return false;
        } else {
            // email is valid
            return true;
        }
    }

    /**
     * Checks whether the given password is valid.
     * A valid password must not be empty and must be at least 6 characters long.
     * @param password the password string entered by the user
     * @return true if the password is valid, false otherwise
     */
    boolean checkIfPasswordIsValid(String password){
        // check if password was set
        if (password.isEmpty()){
            // password field is empty - notify the user
            Toast.makeText(context, "Please enter your password", Toast.LENGTH_SHORT).show();
            return false;
        }
        // check if password is in the correct format
        else if (password.length() < 6){
            // password is shorter than the minimum required length - notify the user
            Toast.makeText(context, "Please enter a password of at least 6 characters",  Toast.LENGTH_SHORT).show();
            return false;
        } else {
            // password is valid
            return true;
        }
    }
}