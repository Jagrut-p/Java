package eCommerceExceptionTask;

import java.util.InputMismatchException;
import java.util.Scanner;
public class Product 
{
	public static void checkWithDrawlAmount(int balance)
	{
		
	}
	public static void main(String[] args) throws BalanceInsufficientException {

		Scanner sc = new Scanner(System.in);
		 int pid[] = new int[5];
		int quantity,balance = 500,i,amount;
		try
		{
			System.out.println("Enter the Product ID in Array: ");
			for(i=0;i<5;i++)
			{				
				pid[i] = sc.nextInt();
			}
			System.out.println("Enter the Quantity: ");
			quantity = sc.nextInt();
			System.out.println("Enter the Available Balance: ");
			amount = sc.nextInt();
			//600 > 500
			if(amount > balance)
			{
				throw new BalanceInsufficientException("Amount is too big, balance is not that much!!");
			}
			balance =- amount;
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			e.toString();
			e.printStackTrace();
		}
		catch(InputMismatchException e)
		{
			System.out.println(e.getMessage());
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage());
		}
		catch(BalanceInsufficientException e)
		{
			System.out.println(e.getMessage());
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("Visit Again!");
		}
	}
}
