package com.example.programming

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
//creation of global variables for easy access in the Login Method
    var GlobalUsername:String="";
    var GlobalPassword:String="";

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //Declaration of the variables
        var Username:String="";
        var Password:String="";
        var Phonenumber:String="";
        var validUsername:Boolean=false;
        var validPassword:Boolean=false;
        var validPhonenumber:Boolean=false;
        //Declaration of the EditTexts and Buttons
        val username = findViewById<EditText>(R.id.username)
        val phonenumber = findViewById<EditText>(R.id.phonenumber)
        val password = findViewById<EditText>(R.id.password)
        val error = findViewById<TextView>(R.id.error)
    val submit = findViewById<Button>(R.id.submit)
        //Onclick Listener for retrieving text when the button is clicked and procession it to send feedback to the user
        submit.setOnClickListener {
            Username = username.text.toString()
            Phonenumber = phonenumber.text.toString()
            Password = password.text.toString()
        if(Username==""||Password==""||Phonenumber==""){
            error.setText("Please fill all the fields")
        }else{
            //Using the methods to process the usernames and getting a response back and storing it in variables
            validUsername = checkUsername(Username)
            validPhonenumber=checkPhoneNumber(Phonenumber)
            validPassword=checkPassword(Password)
        }
            //Checking the variables to send feedback to the user to do the necessary changes
            if(validUsername==false){
                error.setText("Invalid Username")
            }else if(validPhonenumber==false){
                error.setText("Invalid Phone Number")
            }else if(validPassword==false){
                error.setText("Invalid Password")
            }else{
                setContentView(R.layout.loginpage)
                GlobalPassword=Password
                GlobalUsername=Username
            }
        }
    }
    //Method to get the data from the user and send feedback to the user
    fun fetchLoginDetails(view: View){
        val loginusername = findViewById<EditText>(R.id.Loginusername)
        val loginpassword = findViewById<EditText>(R.id.Loginpassword)
        val Loginpassword=loginpassword.text.toString()
        val Loginusername=loginusername.text.toString()
        val Loginerror = findViewById<TextView>(R.id.Loginerror)
        if(Loginpassword==null||Loginusername==null){
            Loginerror.setText("Please fill all the fields")
        }else{
            LoginUser(GlobalUsername,GlobalPassword,Loginusername,Loginpassword)
        }
    }

    fun checkUsername(Username: String): Boolean {
        var ValidUsername: Boolean = false
        var NameLength: Int = Username.length
        if (NameLength > 5) {
            ValidUsername = false
        } else {
            for (v in 0..NameLength - 1) {
                if (Username[v] == '_') {
                    ValidUsername = true
                }
            }
        }
        return ValidUsername
    }
    fun checkPhoneNumber(Phonenumber: String): Boolean {
        var ValidPhoneNumber: Boolean = false

        if (Phonenumber.contains("+27")) { ValidPhoneNumber = true }

        return ValidPhoneNumber
    }
    fun checkPassword(Password: String): Boolean {
        var ValidPassword: Boolean = false
        if (Password.length < 8) {
        } else {
            if (Password.contains("!") || Password.contains("@") || Password.contains("#") || Password.contains(
                    "$"
                ) || Password.contains("%") || Password.contains("^") ||
                Password.contains("&") || Password.contains("*") || Password.contains("(") || Password.contains(
                    ")"
                ) || Password.contains("_") || Password.contains("-") || Password.contains("+") || Password.contains(
                    "="
                )
            ) {
                ValidPassword = true
            }
        }
        return ValidPassword
    }
    fun LoginUser(
        Username: String?,
        Password: String?,
        LoginUserInput: String?,
        LoginUserPasswordInput: String?
    ) {
        val Loginerror = findViewById<TextView>(R.id.Loginerror)
        var VerifyUserDetails: Boolean = false
        if (Username == LoginUserInput && Password == LoginUserPasswordInput) {
            Loginerror.setText("Login Successful homepage is still in development")
        } else {

            Loginerror.setText("Invalid Username or Password")
        }
    }
}

