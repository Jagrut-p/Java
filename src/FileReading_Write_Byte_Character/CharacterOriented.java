package FileReading_Write_Byte_Character;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class CharacterOriented 
{
	public static void main(String[] args) {		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Text to be printed in file: ");
		String data = sc.nextLine();
		FileWriter fw = null;
		try
		(FileWrite fw = new FileWriter("100HELLO.txt"))
		{
			fw.write(data);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
}
