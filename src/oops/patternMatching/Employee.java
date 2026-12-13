package oops.patternMatching;

public class Employee extends Person
{
	int salary, id;
	String desgn;
	public Employee(int id, String name, int salary, String desgn)
	{
		super(name);
		this.id = id;
		this.salary = salary;
		this.desgn = desgn;
	}
	public void dispData()
	{
		System.out.println(id + " " + name + salary+ desgn);
	}
}
