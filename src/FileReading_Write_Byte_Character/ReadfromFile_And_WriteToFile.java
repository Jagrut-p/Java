package FileReading_Write_Byte_Character;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class ReadfromFile_And_WriteToFile {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		FileInputStream fin = null;
		FileOutputStream fout = null;
		try {
			fin = new FileInputStream(
					"C:\\Users\\Jagrut Panjabi\\eclipse-workspace\\Java\\src\\iotopic\\byteoperation\\ReadfromFile1.java");
			fout = new FileOutputStream(
					"C:\\Users\\Jagrut Panjabi\\eclipse-workspace\\Java\\src\\iotopic\\byteoperation\\DupReadfromFile.java");
			int temp;
			while ((temp = fin.read()) != -1) {
				System.out.print((char) temp);
				fout.write(temp);
			}
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				fin.close();
				fout.close();
			} catch (IOException e) {
				e.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
