package assignments;
import java.util.ArrayList;
import java.util.Arrays;
public class ArrayListProgram47 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("Ram");
		a1.add("Sita");
		a1.add("Raghu");
		a1.add("Aarav");
		a1.add("Hello");
		System.out.println(a1);
		
		a1.add(3, "Geeta");
		System.out.print("The collection a1 ->");
		System.out.println(a1);
		ArrayList<Integer> a3=new ArrayList<>(Arrays.asList(10,20,30));
		System.out.println(a3);
		boolean b = a1.contains("Ram");
		if(b)
		{
			System.out.println("Object Ram is present in a1 collection");
		}
		
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("Ram");
		a2.add("Sita");
		a2.add("Raghu");
		a2.add("Geeta");
		a2.add("Aarav");
		a2.add("Hello");
		System.out.print("The collection a2 ->");
		System.out.println(a2);
		if(a1.equals(a2))
		{
		System.out.println("collection a1 and a2 are equal");
		}
		else
		{
			System.out.println("collection a1 and a2 are not equal");
			
		}
		
		boolean b1 = a1.isEmpty();
		if(b1)
		{
			System.out.println("collection a1 is empty");
		}
		else
		{
			System.out.println("collection a1 is not empty");
		}
	}
}
