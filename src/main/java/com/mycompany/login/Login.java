/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login;

/**
 *
 * @author Student
 */
public class Login {

    private String username;
    private String password;
    private String cellPhoneNumber;

    // Constructor
    public Login(String username, String password, String cellPhoneNumber) {
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    /**
     * Checks that the username contains an underscore (_)
     * and is no more than 5 characters long.
     */
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    /**
     * Checks that the password meets complexity requirements:
     * - At least 8 characters long
     * - Contains a capital letter
     * - Contains a number
     * - Contains a special character
     */
    public boolean checkPasswordComplexity() {
        if (password.length() < 8) return false;

        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return hasUpper && hasDigit && hasSpecial;
    }

    /**
     * Checks that the cell phone number contains the international
     * country code and is no more than 10 characters long (after the +).
     * South African format: +27XXXXXXXXX
     */
    public boolean checkCellPhoneNumber() {
        // Must start with + and have a country code, total no more than 12 chars
        if (cellPhoneNumber == null) return false;
        // Regex: starts with +, followed by digits, total length <= 12
        return cellPhoneNumber.matches("^\\+[0-9]{10}$");
    }

    /**
     * Returns registration message based on username, password, and cell phone validation.
     */
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username " +
                   "contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password " +
                   "contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell number is incorrectly formatted or does not contain an international code; " +
                   "please correct the number and try again.";
        }
        return "Username successfully captured.\nPassword successfully captured.\nCell number successfully captured.";
    }

    /**
     * Verifies login credentials against stored credentials.
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    /**
     * Returns the login status message.
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword,
                                    String firstName, String lastName) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // -------------------------
    // MAIN METHOD - Entry Point
    // -------------------------
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("=== REGISTRATION ===");

        System.out.print("Enter username (must contain _ and be max 5 chars): ");
        String username = scanner.nextLine();

        System.out.print("Enter password (min 8 chars, 1 capital, 1 number, 1 special char): ");
        String password = scanner.nextLine();

        System.out.print("Enter South African cell phone number (e.g. +27838968976): ");
        String cellPhone = scanner.nextLine();

        Login user = new Login(username, password, cellPhone);

        String registrationResult = user.registerUser();
        System.out.println("\n" + registrationResult);

        // Only proceed to login if registration was successful
        if (registrationResult.contains("successfully captured")) {
            System.out.println("\n=== LOGIN ===");
            System.out.print("Enter your first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter your last name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter username to login: ");
            String loginUsername = scanner.nextLine();

            System.out.print("Enter password to login: ");
            String loginPassword = scanner.nextLine();

            String loginStatus = user.returnLoginStatus(loginUsername, loginPassword, firstName, lastName);
            System.out.println("\n" + loginStatus);
        }

        scanner.close();
    }
}

