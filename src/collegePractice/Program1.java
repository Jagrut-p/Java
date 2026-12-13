package collegePractice;
class Person
{
	String name;
	double basicPay;
	void salary()
	{
		System.out.println(basicPay + 5000);
	}
	double tax()
	{
		return basicPay * 0.10;
	}
}
public class Program1
{
	public static void main(String args[])
	{
		Person p1 = new Person();
		p1.name = "Hello";
		p1.basicPay = 40000;
		System.out.println("P1 Name: " + p1.name + " Tax: " + p1.tax());
		p1.salary();
		Person p2 = new Person();
		p2.name = "World";
	}
}