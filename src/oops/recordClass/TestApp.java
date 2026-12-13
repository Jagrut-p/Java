package oops.recordClass;

public class TestApp 
{
	public static void main(String[] args) 
	{
		Student s1 = new Student(1, "Hello", 33,44);
		System.out.println(s1);
		System.out.println(s1.rno());
		System.out.println(s1.name());
		System.out.println(s1.marks());
		System.out.println(s1.std());
	}
}
