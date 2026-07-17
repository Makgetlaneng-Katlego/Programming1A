<?php 
session_start();
$LoginUsername=$_POST["LoginUsername"];
$LoginPass=$_POST["LoginPass"];
if($_SESSION["username"]==$LoginUsername && $_SESSION["Password"]==$LoginPass){
	echo "Welcome ". $LoginUsername;
}else{
	echo "invalid credentials";
} echo "Feature beyond here are still under development";
?>