package assignments;

public class GlobalVariables 
{ 
	int a = 10;
	static int b = 20;

	public static void main(String[] args) 
	{
		//WAP to call static and non static global variable
     GlobalVariables g1 = new GlobalVariables();
     System.out.println("the value of non static global variable is ->");
     System.out.println(g1.a);
     System.out.println("the value of static global variable is ->");
     System.out.println(b);
	}

}
