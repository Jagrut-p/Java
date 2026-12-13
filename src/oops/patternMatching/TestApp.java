package oops.patternMatching;

public class TestApp 
{
	public static void main(String[] args) 
	{
		Person p1 = new Student(1, "Hello", 10,20);
		if(p1 instanceof Student s)
		{
//			Student s = (Student)p1;
			s.dispData();
		}
		else if(p1 instanceof Employee e)
		{
//			Employee e = (Employee)p1;
			e.dispData();
		}
	}
}
