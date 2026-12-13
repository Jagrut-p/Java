public class student_Serialize_TestApp2 {
	public static void main(String[] args) {
		try (
		FileOutputStream fin = new FileOutputStream("null"); 
		ObjectInputStream oin = new ObjectInputStream(fin);
		) 
		{
			Object obj = oin.readObject();
			if(obj instanceof Student_Serialize)
			{
				Student s = (Student)obj;
				s.display();
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
