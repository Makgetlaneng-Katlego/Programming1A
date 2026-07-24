const Respond=document.getElementById("result");

function validateForm(){
let UsernameTextBox=document.getElementById("Username");
let PasswordTextBox=document.getElementById("Password");
let PhonenumberTextBox=document.getElementById("Phonenumber");
 Username=UsernameTextBox.value;
Password=PasswordTextBox.value;
let Phonenumber=PhonenumberTextBox.value;
let Username=document.getElementById("Username").value;
let Password=document.getElementById("Password").value;
let isValidUsername=validateUsername(Username);
if(!isValidUsername){
    Respond.innerHTML="Username is not correctly formatted; please ensure that your username constains an underscore and is no than five characters in length";
}
let isValidPassword=validatePassword(Password);
if(!isValidPassword){
    Respond.innerHTML="Password is not correctly formatted; please ensure that your password is at least eight characters in length and contains at least one of the following special characters: !@#$%^&*()-+";
}
let isValidPhonenumber=validatePhonenumber(Phonenumber);
if(!isValidPhonenumber){
    Respond.innerHTML="Phonenumber is not correctly formatted; please ensure that your phonenumber starts with +27";
}
if(isValidUsername && isValidPassword && isValidPhonenumber){
window.location.href="loginpage.html";
localStorage.setItem("Username", Username);
localStorage.setItem("Password", Password);
}
}
function validateUsername(Username){
    let UsernameLength=Username.length;
    let validUsername=false;
    if(UsernameLength>5){
        validUsername=false;
    }else{
        if(Username.includes("_")){
            validUsername=true;
        }
    }
    return validUsername;
}
function validatePassword(Password){
    let PasswordLength=Password.length;
    let validPassword=false;
    if(PasswordLength<8){
        validPassword=false;
    }else{
        if(Password.includes("!") || Password.includes("@") || Password.includes("#") || Password.includes("$") || Password.includes("%") || Password.includes("^") || Password.includes("&") || Password.includes("*") || Password.includes("(") || Password.includes(")") || Password.includes("-") || Password.includes("+")){
        validPassword=true;
        }
    }
    return validPassword;
}
function validatePhonenumber(Phonenumber){
if(Phonenumber.includes("+27")){
    return true;
}else{
    return false;
}
}
function validateLogin(){
    let LoginUsernameText=document.getElementById("LoginUsername");
    let LoginUsername=LoginUsernameText.value;
    let LoginPasswordText=document.getElementById("LoginPassword");
    let Username=localStorage.getItem("Username");
    let Password=localStorage.getItem("Password");
    let LoginPassword=LoginPasswordText.value;
    if(LoginUsername===Username && LoginPassword===Password){
        
alert("You have successfully logged in");
 location.replace("./homepage.html");

        
    }
}