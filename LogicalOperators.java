package assignments;

public class LogicalOperators {

	public static void main(String[] args) {
		int a= 10, b= 8, c=5;
		if(a<b && b>c)
		{
			System.out.println("and operator");
		}
		if(a<b || b<c)
		{
			System.out.println("or operator");
		}
		if(!(a<b && b>c))
		{
			System.out.println("NAND operator");
		}
		if(!(a<b || b<c))
		{
			System.out.println("NOR operator");
		}
	}

}
