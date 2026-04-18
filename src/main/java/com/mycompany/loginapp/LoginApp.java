/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginapp;

/**
 *
 * @author Student
 */

import javax.swing.JOptionPane; 
import java.util.regex.Pattern;

public class LoginApp {

    public static void main(String[] args) {
        Login login = new Login(); // Create a Login object to handle registration and login logic

        // Display welcome message
        JOptionPane.showMessageDialog(null, "=== Welcome to the Registration and Login System ===");

        // Get user input for registration
        String firstName = JOptionPane.showInputDialog("Enter your first name:");
        String lastName = JOptionPane.showInputDialog("Enter your last name:");
        String username = JOptionPane.showInputDialog("Create a username:");
        String password = JOptionPane.showInputDialog("Create a password:");
        String cellNumber = JOptionPane.showInputDialog("Enter your South African cell phone number (include +27):");

        // Attempt to register the user and store the result message
        String registrationMessage = login.registerUser(username, password, cellNumber, firstName, lastName);
        JOptionPane.showMessageDialog(null, registrationMessage); // Show registration result

        // If registration fails, exit the program early
        if (!registrationMessage.equals("User successfully registered!")) {
            JOptionPane.showMessageDialog(null, "Registration failed. Exiting program.");
            return;
        }

        // Display login section header
        JOptionPane.showMessageDialog(null, "\n=== Login ===");

        // Get login input
        String loginUsername = JOptionPane.showInputDialog("Enter your username:");
        String loginPassword = JOptionPane.showInputDialog("Enter your password:");

        // Check login credentials and display result
        String loginMessage = login.returnLoginStatus(loginUsername, loginPassword);
        JOptionPane.showMessageDialog(null, loginMessage);
    }
}

class Login {
    // Variables to store registered user details
    private String registeredUsername;
    private String registeredPassword;
    private String firstName;
    private String lastName;

    // Method to validate username
    public boolean checkUserName(String username) {
        // Username must contain "_" and be no longer than 5 characters
        return username.contains("_") && username.length() <= 5;
    }

    // Method to validate password complexity
    public boolean checkPasswordComplexity(String password) {
        return password.length() >= 8 && // Must be at least 8 characters long
               Pattern.compile("[A-Z]").matcher(password).find() && // Must contain an uppercase letter
               Pattern.compile("[0-9]").matcher(password).find() && // Must contain a number
               Pattern.compile("[^a-zA-Z0-9]").matcher(password).find(); // Must contain a special character
    }

    // Method to validate South African cell number format
    public boolean checkCellPhoneNumber(String number) {
        // Must start with +27 and be followed by exactly 9 digits
        return Pattern.matches("^\\+27[0-9]{9}$", number);
    }

    // Method to register the user and return a status message
    public String registerUser(String username, String password, String cellNumber, String firstName, String lastName) {

        // Validate username
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        // Validate password
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        // Validate cell phone number
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // Store user details if all validations pass
        this.registeredUsername = username;
        this.registeredPassword = password;
        this.firstName = firstName;
        this.lastName = lastName;

        // Return success message
        return "User successfully registered!";
    }

    // Method to check if login credentials match stored details
    public boolean loginUser(String inputUsername, String inputPassword) {
        return inputUsername.equals(registeredUsername) && inputPassword.equals(registeredPassword);
    }

    // Method to return login status message
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            // Successful login message with user's name
            return "Welcome " + firstName + ", " + lastName + " it is great to see you.";
        } else {
            // Failed login message
            return "Username or password incorrect, please try again.";
        }
    }
}
