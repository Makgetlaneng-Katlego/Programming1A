Start

Declarations

String Username

String Password

String PhoneNumber


Output “Enter Username”

Username= Input

Boolean ValidUsername=checkUserName(Username)

While ValidUsername!=true

Output “Username is not correctly formatted; please ensure that your username constains an underscore and is no than five characters in length”


Output “Enter your phone Number”

PhoneNumber=Input

Boolean ValidUserCellNumber=checkCellNumber(PhoneNumber)


while ValidCeuserCellNumber!=true

Output”Cell phone Number incorrectly formatted or does not contain international code(+27)”

Ouput”Re-enter your cell phone Number”

PhoneNumber=Input

checkCellNumber(PhoneNumber)

endWhile

 

Output “Enter your Password”

Password=Input

Boolean ValidUserPass=checkPassword(Password)


while ValidUserPass !=true Do

Output “Password is not correctly formatted; Please ensure that the password contains at least, a capital letter, special character and is at least 8 letters long”

Output”Please re-enter your password”

Password=Input

ValidUserPass=checkPassword(Password)

end while



Output “Enter your Username”

String loginInput=Input

Output” Enter your Password”

String loginPass= input


Boolean UserVerified =LoginUser()

If UserVerified=True

	Then

	Output “welcome “Username””

	else

	Output “Invalid Username or password”

	endIf

end


Function checkUsername(String Username) returns Boolean ValidUsername

Int NameLength

ValidUsername=false

NameLength=Length(Username)

if NameLength\>5

 Then

 ValidUsername=false

else

For i=0 To NameLength

if Username\[i\]=”\_” //String Indexing similar to C\# string indexing

ValidUsername=true

end if

end for

end Function


Function checkPasswordComplexity(String Password) returns ValidPassword

ValidPassword=false

Int PassLength= Length(Username)

If PassLength\>8

then For int i=0 to PassLength


if Password\[i\]=”!” || Password\[i\]=”@” || Password\[i\]=”\#” ||Password\[i\]=”$”||Password\[i\]=”%”|| Password\[i\]=”^” || Password\[i\]=”&” ||Password\[i\]=”\*”||Password\[i\]=”(“||Password\[i\]=”) ||Password\[i\]=”\_” || Password\[i\]=”-” ||Password\[i\]=”+”||Password\[i\]=”=”


Then ValidPassword=true

end for

end function


Function LoginUser(String Username, String Password, String loginInput, String loginPass) Boolean VerifyUser

VerifyUser=false

If Username==loginInput AND Password==loginPass

Then

 VerifyUser=true

endif

end function


Function checkCellNumber (String CellNumber) Returns Boolean ValidNumber

ValidNumber=false

String number=Substring(CellNumber,0,2)

if Length(CellNumber)-1==12

 if number==”+27”

then ValidNumber=True

endIf

end function


This is the code required to complete part one of Programming 1A 2026

