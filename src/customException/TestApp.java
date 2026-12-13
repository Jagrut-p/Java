package customException;
import java.util.Scanner;
public class TestApp 
{
	public static void inputForValidAge(int age) throws invalidAgeException
	{
		if(age < 18)
		{
			throw new invalidAgeException("\nEnter a valid Age");
		}
		else
		{
			System.out.println("Age Entered is Valid");
		}
	}
	public static void main(String[] args) throws invalidAgeException
	{
		int age;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age: ");
		age = sc.nextInt();
		try
		{
			inputForValidAge(age);
		}
		catch(invalidAgeException e)
		{
			System.out.println("Catch Block Handling the exception");
			e.printStackTrace();
			
		}
		System.out.println("EXIT");
	}
}
