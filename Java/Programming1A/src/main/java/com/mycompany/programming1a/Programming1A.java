/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.programming1a;

import java.util.Scanner;

/**
 *
 * @author makge
 */
public class Programming1A {

    public static void main(String[] args) {
        //Declarations of the main variables to be used
        Scanner S = new Scanner(System.in);
        String Username = "";
        String Password = "";
        String PhoneNumber = "";

        System.out.print("Enter Your Username ");
        Username = S.nextLine();
        boolean ValidUsername = false;

        while (ValidUsername == false) {

            if (Username.isEmpty()) {// Deals with the null insertion error by not allowing the system to pass an empty string to the logic behind the username 
                System.out.println("Please enter A Username!");
                System.out.print("Enter Your Username: ");

                Username = S.nextLine();
            } else {
                //Passing the Username to the method that checks the validity of the user 
                ValidUsername = checkUserName(Username);
                //System.out.println("Reached else statement");
                if (ValidUsername == false) {
                    System.out.println("Username is not correctly formatted; please ensure that your username constains an underscore and is no than five characters in length");
                    //System.out.println("Enter the second if statement to check the Username format");
                    System.out.print("Enter Your Username: ");
                    Username = S.nextLine();
                }
            }
            ValidUsername = checkUserName(Username);
            // System.out.println(ValidUsername);
        }

        System.out.println("Enter your phone number (Ensure that the number contains +27)");
        PhoneNumber = S.nextLine();
        boolean ValidNumber = false;
        //While loop to ensure that the user remains indefinetly whilst the entered number is false
        //The ValidNumber boolean is declared false to ensure that the while loop runs atleas once.
        while (!ValidNumber) {

            // if statement to ensure that the and empty string is not passed to the method and prevents null errors
            if (PhoneNumber.isEmpty()) {
                System.out.println("Please enter your phone numer");
                PhoneNumber = S.nextLine();
            } else {
                ValidNumber = checkCellNumber(PhoneNumber);

                if (!ValidNumber) {
                    System.out.println("Cell phone Number incorrectly formatted or does not contain international code(+27)");
                    System.out.println("Enter your phone number");
                    PhoneNumber = S.nextLine();
                }

            }
            //System.out.println(ValidNumber);
        }

        System.out.println("Enter your passowrd");
        Password = S.nextLine();
        boolean ValidPassword = false;
        while (ValidPassword == false) {
            if (Password.isEmpty()) {
                System.out.println("Please enter the a phone number");
                Password = S.nextLine();
            } else {
                ValidPassword = checkPasswordComplexity(Password);
                if (ValidPassword == false) {
                    System.out.println("Password is not correctly formatted; Please ensure that the password contains at least, a capital letter, special character and is at least 8 letters long");
                    System.out.println("Please re-enter your password");
                    Password = S.nextLine();
                }
            }
        }
        System.out.println("Welcome to login");
        System.out.println("Enter your Username");
        String LoginName = S.nextLine();
        System.out.println("Enter your Passowrd");
        String LoginPass = S.nextLine();
        boolean ValidCredentials = LoginUser(Username, Password, LoginName, LoginPass);
        if (ValidCredentials == false) {

            System.out.println("Your credentials are invalid");
        } else {
            System.out.println("welcome " + Username);
            System.err.println("welcome " + Username);
        }

    }

    public static boolean checkUserName(String Username) {
        boolean ValidUsername = false;
        int NameLength = Username.length();
        if (NameLength > 5) {
            ValidUsername = false;
        } else {
            if (Username.contains("_")) {
                ValidUsername = true;
            }
        }
        return ValidUsername;
    }

    public static boolean checkPasswordComplexity(String Password) {
        boolean ValidPassword = false;
        int PasswordLength = Password.length();
        if (PasswordLength < 8) {
            ValidPassword = false;

        } else {
            if (Password.contains("!") || Password.contains("@") || Password.contains("#") || Password.contains("$") || Password.contains("%") || Password.contains("^") || Password.contains("&") || Password.contains("*") || Password.contains("(") || Password.contains(")") || Password.contains("_") || Password.contains("-") || Password.contains("+") || Password.contains("=")) {
                ValidPassword = true;
            }
        }
        return ValidPassword;
    }

    public static boolean LoginUser(String Username, String Password, String loginUsername, String loginPassword) {
        boolean VerifyUser = false;
        if (Username == loginUsername && Password == loginPassword) {
            VerifyUser = true;
        }
        return VerifyUser;
    }

    public static boolean checkCellNumber(String CellNumber) {
        boolean ValidNumber = false;

        if (CellNumber.contains("+27")) {
            ValidNumber = true;

        } else {
            ValidNumber = false;
        }

        return ValidNumber;
    }
}
