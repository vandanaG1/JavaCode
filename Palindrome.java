package assignments;

import java.util.Scanner;

public class Palindrome 
{

	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("enter the word");
		String input = s1.nextLine();
		System.out.println("the input word");
		System.out.println(input);
		String output = "";
		for(int i = input.length()-1;i>=0;i--)
		{
			char b =input.charAt(i);
			output = output+b;
		}
		System.out.println("the output word");
		System.out.println(output);
		if(input.equalsIgnoreCase(output))
			//if(input==output)
		{
			System.out.println("palindrome");
		}
		else
		{
			System.out.println("not a palindrome");
		}
		s1.close();

	}

}

