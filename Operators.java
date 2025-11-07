package assignments;

public class Operators 
{
	static void add()
    {
            int a=10, b=10;
            int c=a+b;
            System.out.println(c);
    }
    static void sub()
    {
            int a=30, b=20;
            int c=a-b;
            System.out.println(c);
    }
    static void mul()
    {
            int a=10;
            int b=20;
            int c=a*b;
            System.out.println(c);
    }
    static void div()
    {
            int a=10;
            int b=20;
            int c=b/a;
            System.out.println(c);
    }
    static void mod()
    {
            int a=10;
            int b=29;
            int c=b%a;
            System.out.println(c);
    }

	public static void main(String[] args) 
	{
		add();
		sub();
		mul();
		div();
		mod();
	}

}
