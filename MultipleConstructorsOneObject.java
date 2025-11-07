package assignments;
class SuperClassA
{
	SuperClassA()
	{
		this(10);
		System.out.println("constructor1");
	}
	SuperClassA(int a)
	{
		this("hello");
		System.out.println("constructor2");
	}
	SuperClassA(String s)
	{
		this(true);
		System.out.println("constructor3");
	}
	SuperClassA(Boolean b)
	{
		this(10,20);
		System.out.println("constructor4");
	}
	SuperClassA(int a, int b)
	{
		System.out.println("constructor5");
	}
}

public class MultipleConstructorsOneObject extends SuperClassA
{
	MultipleConstructorsOneObject()
	{
		this(10);
		System.out.println("constructor6");
	}
	MultipleConstructorsOneObject(int a)
	{
		this("hell0");
		System.out.println("constructor7");
	}
	MultipleConstructorsOneObject(String s)
	{
		this(false);
		System.out.println("constructor8");
	}
	MultipleConstructorsOneObject(Boolean b)
	{
		this(10,20);
		System.out.println("constructor9");
	}
	MultipleConstructorsOneObject(int a, int b)
	{
		super();
		System.out.println("constructor10");
	}
	public static void main(String[] args) 
	{
		//WAP there is child class with 5 constuctor and parent class with 5 constuctor 
		//with 1 object can we call the constuctor if yes how?
       new MultipleConstructorsOneObject();
       
	}

}
