package assignments;

import java.util.Scanner;

public class ScannerClass 
{
	static Scanner sc = new Scanner(System.in);

    public void nonStaticMethod() 
    {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name);
    }
    public static void staticMethod() 
    {
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Your age is: " + age);
        
    }
	public static void main(String[] args) 
	{
		// WAP to create scanner object globally and use it in both static and 
		//non static method
		 ScannerClass a1 = new ScannerClass();
	     a1.nonStaticMethod();
	     staticMethod();
	        
	}

}
