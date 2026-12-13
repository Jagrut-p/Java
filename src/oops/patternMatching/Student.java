package oops.patternMatching;

public class Student extends Person 
{
	int rno, marks, std;
	public Student(int rno, String name, int marks, int std)
	{
		super(name);
		this.rno = rno;
		this.marks = marks;
		this.std = std;
	}
	public void dispData()
	{
		System.out.println(rno + " " + name + std + marks);
	}
}
