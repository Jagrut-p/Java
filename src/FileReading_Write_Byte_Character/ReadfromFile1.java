package FileReading_Write_Byte_Character;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class ReadfromFile1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			int temp;
			FileInputStream fin = new FileInputStream("C:\\Users\\Jagrut Panjabi\\eclipse-workspace\\Java\\First.txt");
			while ((temp = fin.read()) != -1) {
				System.out.print((char) temp);
			}
			fin.read();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
