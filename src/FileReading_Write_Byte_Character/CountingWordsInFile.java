package FileReading_Write_Byte_Character;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class CountingWordsInFile {
	public static void main(String[] args) 
	{
		boolean flag = true;
		String data = null;
		int count = 0;
		Scanner sc = new Scanner(System.in);
		FileInputStream fin = null;
		StringBuilder sb = new StringBuilder();
		try
		{
			int temp;
			fin = new FileInputStream("C:\\Users\\Jagrut Panjabi\\eclipse-workspace\\Java\\First.txt");
			while((temp = fin.read()) != -1)
			{
//				System.out.print((char)temp);
				sb.append((char)temp);
				data = sb.toString();
				System.out.print(sb);
			}
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			try
			{
				fin.close();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		String words[] = data.split("[^a-zA-Z0-9_]+");
		System.out.println("\n");
		System.out.println("Word Length " + words.length);
		for(int i=0;i<words.length;i++)
		{
			System.out.println("word [" + i + "]: "  + words[i]);
		}
	}
}
