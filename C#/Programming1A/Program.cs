namespace Programming1A
{
    internal class Program
    {
        static void Main(string[] args)
        {
            string Username = "";
            string Password = "";
            string PhoneNumber = "";

            Console.WriteLine("Enter username");
            Username = Console.ReadLine();
            // bool store as false to ensure that the while loop will run at least once to validate the username
            bool ValidUsername = false;
            //while loop to ensure the user does not leave with out entering a proper username
            while (ValidUsername == false)
            {
                //If statement to prevent null pointer errors in the when the type is going to be passed
                if (Username == "")
                {
                    Console.WriteLine("Please Enter Usename");
                }
                else
                {
                    ValidUsername = checkUserName(Username);
                    //if statement to give feedback on whether the username is valid or not
                    if (ValidUsername == false)
                    {
                        Console.WriteLine("Username is not correctly formatted; please ensure that your username constains an underscore and is no than five characters in length");
                        Console.WriteLine("Enter your username");
                        Username = Console.ReadLine();
                    }
                }

            }
            Console.WriteLine("Enter your phone Number");
            PhoneNumber = Console.ReadLine();
            bool ValidPhoneNumber = false;
            while (ValidPhoneNumber == false)
            {
                if (PhoneNumber == "")
                {
                    Console.WriteLine("Please Enter your phone number");
                    PhoneNumber = Console.ReadLine();
                }
                else
                {
                    ValidPhoneNumber = checkPhoneNumber(PhoneNumber);
                    if (ValidPhoneNumber == false)
                    {
                        Console.WriteLine("Cell phone Number incorrectly formatted or does not contain international code(+27)");
                        Console.WriteLine("Enter your PhoneNumber");
                        PhoneNumber = Console.ReadLine();
                    }
                }
            }





            Console.WriteLine("Enter your password");
            Password = Console.ReadLine();
            bool ValidPassword = false;
            while (ValidPassword == false)
            {
                if (Password == "")
                {
                    Console.WriteLine("Enter a Password");
                    Password = Console.ReadLine();
                }
                else
                {
                    ValidPassword = checkPasswordComplexity(Password);
                    if (ValidPassword == false)
                    {
                        Console.WriteLine("Password is not correctly formatted; Please ensure that the password contains at least, a capital letter, special character and is at least 8 letters long”");
                        Console.WriteLine("Enter your password");
                        Password = Console.ReadLine();
                        Console.WriteLine(ValidPassword);
                    }
                }
            }
            Console.ReadLine();

        }

        //This method is here to check Whether the phoneNumber Contains +27 and will return a boolean for the status of the number
        static bool checkPhoneNumber(string CellNumber)
        {
            bool ValidNumber = false;
            if (CellNumber.Contains("+27")) { ValidNumber = true; }
            else
            {
                ValidNumber = false;
            }
                return ValidNumber;
        }
            //This method to check whether the username contains an underscore and is less that 5 characters long in length
            static bool checkUserName(string Username)
            {
                int UsernameLength = Username.Length;
                bool ValidUsername = false;
                if (UsernameLength < 5)
                {
                    if (Username.Contains("_")) { 
                    ValidUsername = true; }
                    else { ValidUsername = false; }
                }

                return ValidUsername;
            }
            // This method will check the password complexity and if the length the password is greater than 8
            static bool checkPasswordComplexity(string Password)
            {
                bool ValidPassword = false;
                int passwordLength = Password.Length;
                if (passwordLength > 8)
                {
                    if (Password.Contains("!") || Password.Contains("@") || Password.Contains("#") || Password.Contains("$") || Password.Contains("%") || Password.Contains("^") || Password.Contains("&") || Password.Contains("*") || Password.Contains("(") || Password.Contains("=") || Password.Contains("_") || Password.Contains("-") || Password.Contains("+") || Password.Contains(")"))
                    {
                        ValidPassword = true;
                    }
                    else
                    {
                        ValidPassword = false;
                    }

                }
                return ValidPassword;
            }
            //method to check the whether the enter value of the users 
            static bool LoginUser(string Username, string Password, string LoginUser, string LoginPassword)
            {
                bool ValidUser = false;
                if (Username == LoginUser && LoginPassword == Password) { ValidUser = true; }

                return ValidUser;
            }

        }
    }

