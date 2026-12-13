package FileReading_Write_Byte_Character;
public class student_Serialize_TestApp1 
{
	public static void main(String[] args) 
	{
		Student s1 = new Student(1,"Rahul",10,100);
		try
		(
			FileOutputStream fout = new FileOutputStream("SerailizeFileOutput.txt");		
			ObjectOutputStream oin = new ObjectOutputStream(fout);
		)
		{
			
			oin.writeObject(s1);
			System.out.println("Successful");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
}
