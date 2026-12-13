package FileReading_Write_Byte_Character;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
public class Student_Serialize implements Serializable
{
	int rno, marks, std;
	String name;
	public Student_Serialize()
	{
		
	}
	public Student_Serialize(int rno, String name, int marks, int std)
	{
		this.rno = rno;
		this.marks = marks;
		this.name = name;
		this.std = std;
	}
	public void display()
	{
		System.out.println("R.No.: " + rno + "Marks: " + marks + "Name: " + name + "Std: " + std);
	}
}
