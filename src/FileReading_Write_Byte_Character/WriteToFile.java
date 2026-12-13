package FileReading_Write_Byte_Character;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;
public class WriteToFile 
{
	public static void main(String[] args) {	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the text to be written in File: ");
		String data = sc.nextLine();
		FileOutputStream fout = null;
		try
		{
			fout = new FileOutputStream("FirstIOProgram.txt");
			byte b[] = data.getBytes();
			fout.write(b);
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		finally
		{
			try
			{
				fout.close();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
		}
	}
}
