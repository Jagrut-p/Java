package FileReading_Write_Byte_Character;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import javax.sound.sampled.UnsupportedAudioFileException;

public class Auto_Closable_Resource {
	public static void main(String[] args) 
	{
		try(FileReader fr = new FileReader("C:\\Users\\Jagrut Panjabi\\eclipse-workspace\\Java\\100Hello.txt"))
		{			
			int temp;
			while((temp = fr.read()) != -1)
			{
				System.out.print((char)temp);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
