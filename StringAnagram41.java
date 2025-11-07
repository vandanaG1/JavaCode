package assignments;

import java.util.Arrays;
import java.util.Scanner;

public class StringAnagram41 
{

	public static void main(String[] args) 
	{
		Scanner s1 = new Scanner(System.in);
		System.out.println("enter the first String");
		String s2 = s1.nextLine();
		System.out.println("enter the second String");
		String s3 = s1.nextLine();
		if(s2.length()!=s3.length())
		{
			System.out.println("not anagram");
		}
		else
		{
			char[] c1 = s2.toCharArray();
			char[] c2 = s3.toCharArray();
			System.out.println("Array before sorting");
			System.out.println(Arrays.toString(c1));
			System.out.println(Arrays.toString(c2));
			System.out.println("Array after sorting");
			Arrays.sort(c1);
            Arrays.sort(c2);
			System.out.println(Arrays.toString(c1));
			System.out.println(Arrays.toString(c2));
			if(Arrays.equals(c1, c2))
			{
				System.out.println("Arrays are anagram");
			}
		}
		
		s1.close();
		

	}

}
