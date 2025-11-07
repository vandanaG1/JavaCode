package assignments;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SplitMethods 
{

	public static void main(String[] args) 
	{
		String s1="this is vandana Godugu";
		String[] a=s1.split(" ",2);
		for(int i=0;i<a.length;i++)
			{
			System.out.println(a[i]);
			}
		String s2="Java Automation 59 batch";
		String[] a1=s2.split(" ");
		System.out.println(Arrays.toString(a1));
		/*for(int i=0;i<a1.length;i++)
			{
			System.out.println(a1[i]);
			}
		String s3="hello";
		String s4 ="HELLO";
		System.out.println(s3.equals(s4));
		System.out.println(s3.equalsIgnoreCase(s4));
		System.out.println(s3.equals("hello"));
		char c = s3.charAt(0);*/
	}

}
