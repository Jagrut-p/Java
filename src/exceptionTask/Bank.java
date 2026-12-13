package exceptionTask;

import java.util.Scanner;

public class Bank {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String suser = "Hello";
		String spass = "Hello123";
		boolean flag = false;
		String pass, user;
		int count = 0;
		while (count != 3 && flag != true) 
		{
			System.out.println("Enter the User Name: ");
			user = sc.nextLine();
			System.out.println("Enter the Password: ");
			pass = sc.nextLine();
			try
			{
			if (user.equals(suser) && pass.equals(spass)) 
			{
				System.out.println("Welcome to Internet Banking");
				flag = true;
			}
			else 
			{
				System.out.println("Invalid User and Password");
				count++;
				throw new AccountLockedException("Invlid User Name or Password");
			}
			}
			catch(AccountLockedException e)
			{
			System.out.println("Programmer: ");
			e.printStackTrace();//for Programmer
			System.out.println("User: " + e.getMessage());// for User
			}
		}
		if (count == 3) 
		{
			System.out.println("Too Many Attempts");
		}
		{
			System.out.println("Thank you for using our banking system.");
		}
	}
}
