<body>
<h2> Response on user details<h2>
<?php
session_start();
//create the sessions to be able to access the data type in the LoginLogic.pho
$_SESSION['username']=$_POST["username"];
$Username=$_POST["username"];
//created to instances of the password and username as the session user name is just there to easily pass data
$PhoneNumber=$_POST["PhoneNumber"];
$Password=$_POST["Pass"];
$_SESSION['Password']=$_POST["Pass"];
$VerifyUsername=checkUsername($Username);
$VerifyPassword=checkPasswordComplexity($Password);
$VerifyPhonenumber=checkPhoneNumber($PhoneNumber);
if(!$VerifyUsername){
echo "Username is not correctly formatted; please ensure that your username constains an underscore and is no than five characters in length";}?><br><?php
if(!$VerifyPassword){
echo "Password is not correctly formatted; Please ensure that the password contains at least, a capital letter, special character and is at least 8 letters long";}?><br><?php
if($VerifyPhonenumber==false){
echo "Cell phone Number incorrectly formatted or does not contain international code(+27)";}
if($VerifyUsername==true && $VerifyPassword==true && $VerifyPhonenumber==true){
openLoginPage();}
//return page to allow the user to go back and input different dat
?><a href="index.php">To return click here</a>
<?php
//function to check the user name whether it meets the requriements
function checkUsername($Username){
	$UsernameLength=strlen($Username);
	$ValidUsername=false;
if($UsernameLength>5){
	$ValidUsername=false;
}else{
	//Str_contains checks whether the strings contains what is after the comma
	//str_contains(varieble_you_check,The_value_you_are_checking)
	if(str_contains($Username,"_")){
		$ValidUsername=true;
	}
}	
	return $ValidUsername;
}
// method to check thether the password meets the requirements
function checkPasswordComplexity($Password){
	$PasswordLength=strlen($Password);//gets the password length
	$Validpassword=false;
	// checks if it is over 8 chars long
	if($PasswordLength<8){
		$Validpassword=false;
	}else{
		//checks for special characters within the password string
		if(str_contains($Password,"@")||str_contains($Password,"!") || str_contains($Password,"#") ||str_contains($Password,"$")||str_contains($Password,"%")|| str_contains($Password,"^") || str_contains($Password,"&") ||str_contains($Password,"*")||str_contains($Password,"("||str_contains($Password,")") ||str_contains($Password,"_") || str_contains($Password,"-") ||str_contains($Password,"+")||str_contains($Password,"=")){
			$Validpassword=true;
		}
	}
	
	return $Validpassword;
}
//checks whether the phone meets the requirements
function checkPhoneNumber($PhoneNumber){
	$ValidPhoneNumber=false;
	// check for the SA international code
	if(str_contains($PhoneNumber,+27)){
	$ValidPhoneNumber=true;
	}else{
		$ValidPhoneNumber=false;
	}
	return $ValidPhoneNumber;
}
// opens the Login page when the user credentials are correct
function openLoginPage(){
	header("Location: LoginPage.php");
	exit;
}
?>