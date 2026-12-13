package nestedTry;

import java.util.Scanner;

import exception.ArithmaticException;

public class TestApp1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// arithmatic
		// arrayIndexOutOf
		// NullPointer
		String s = null;
		int a[] = new int[5];
		int no1, no2, ans;
		System.out.println("Enter the number 1: ");
		no1 = sc.nextInt();
		System.out.println("Enter the number 2: ");
		no2 = sc.nextInt();
		try 
		{
			try 
			{
				ans = no1 / no2;
				System.out.println(ans);
			} 
			catch (ArithmeticException e) 
			{
				e.printStackTrace();
			}
			try
			{
				System.out.println(s.length());
			}
			catch(NullPointerException e)
			{
				e.printStackTrace();
			}
			try 
			{
				a[5] = 100;
			}
			catch(ArrayIndexOutOfBoundsException e)
			{
				e.printStackTrace();
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
