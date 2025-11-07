package assignments;

import java.util.Arrays;
import java.util.Scanner;

public class CopyArraystoAnother 
{

	public static void main(String[] args) 
	{

     Scanner s1=new Scanner(System.in);
     System.out.println("enter the array size");
     int[] input = new int[s1.nextInt()];
     int[] output = new int[input.length];
     for(int i=0, j=0;i<input.length; i++,j++)
     {
    	 System.out.println("enter the value at->"+i);
    	 input[i]=s1.nextInt();
    	 output[j]=input[i];
     }
     System.out.println(Arrays.toString(input));
     System.out.println(Arrays.toString(output));
     s1.close();
     

	}

}

