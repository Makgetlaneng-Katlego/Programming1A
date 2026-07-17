//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var Username:String?=null
    var Password:String?=null
    var PhoneNumber: String?
    println("Enter Username")
    Username = readLine()
    if(Username == null){
        println("Please enter a Username")
        Username = readLine()
    }else{
        var UserValidated: Boolean=checkUsername(Username)
        while(UserValidated==false){
            println("Username is not correctly formatted; please ensure that your username constains an underscore and is no than five characters in length")
            Username = readLine()
            if(Username !== null){
            UserValidated=checkUsername(Username)}

        }
    }
    println("Enter your phone number(Should contain the +27 code)")
    var ValidPhoneNumber:Boolean;
    PhoneNumber = readLine()
    if(PhoneNumber == null){
        println("Please enter a phone number")
        PhoneNumber = readLine()
    }else{
        ValidPhoneNumber=checkPhoneNumber(PhoneNumber)
        while(ValidPhoneNumber==false){
            println("Cell phone Number incorrectly formatted or does not contain international code(+27)")
            PhoneNumber = readLine()
            if(PhoneNumber!=null){
                ValidPhoneNumber=checkPhoneNumber(PhoneNumber)
            }
        }
    }
    println("Enter your password")
    Password = readLine()
    var ValidPassword:Boolean
    if(Password == null){
        println("Please enter a password")
        Password = readLine()
    }else{
        ValidPassword=checkPassword(Password)
        while(ValidPassword==false){
            println("Password is not correctly formatted; Please ensure that the password contains at least, a capital letter, special character and is at least 8 letters long")
            println("Enter your password")
            Password = readLine()
            if(Password!=null){
                ValidPassword=checkPassword(Password)
            }
        }
    }
    println("Welcome to login")
    var LoginUser:String?=null
    var LoginPassword:String?=null
    var VerifySucceed:Boolean=false
    while(VerifySucceed==false){
        println("Enter your Username")
        LoginUser = readLine()
        println("Enter your Password")
        LoginPassword = readLine()
        if(LoginUser==null && LoginPassword==null && Username == null && Password == null){
            println("Please enter a valid credentials")
        }else{
            VerifySucceed=LoginUser(Username,Password,LoginUser,LoginPassword)
        }
    }
println("Welcome to $Username")
println("Feature still in development")
}
fun checkUsername(Username:String):Boolean{
    var ValidUsername:Boolean=false
    var NameLength:Int=Username.length
    if(NameLength>5){
        ValidUsername=false
    }else{
        for(v in 0..NameLength-1 ){
            if(Username[v]== '_'){ValidUsername=true}
        }
    }
    return ValidUsername
}
fun checkPhoneNumber(Password:String):Boolean{
    var ValidPhoneNumber:Boolean=false
    if(Password.length==12){
        if(Password.contains("+27")){
            ValidPhoneNumber=true
        }
    }
    return ValidPhoneNumber
}
fun checkPassword(Password:String):Boolean{
    var ValidPassword:Boolean=false
    if(Password.length<8){
    }else{
        if(Password.contains("!")||Password.contains("@")||Password.contains("#")||Password.contains("$")||Password.contains("%")||Password.contains("^")||
            Password.contains("&")||Password.contains("*")||Password.contains("(")||Password.contains(")")||Password.contains("_")||Password.contains("-")||Password.contains("+")||Password.contains("=")){
            ValidPassword=true
        }
    }
    return ValidPassword
}
fun LoginUser(Username:String?, Password:String?,LoginUserInput:String?,LoginUserPasswordInput:String?):Boolean{
 var VerifyUserDetails:Boolean=false
    if(Username==LoginUserInput && Password==LoginUserPasswordInput){
        VerifyUserDetails=true
    }
    return VerifyUserDetails
}