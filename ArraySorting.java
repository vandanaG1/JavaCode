package assignments;
import java.util.Arrays;
import java.util.Scanner;
public class ArraySorting 
{
    public static void main(String[] args) 
    {
	  Scanner s1= new Scanner(System.in);
	  System.out.println("enter the size of array");
	  int[] input= new int[s1.nextInt()];
	  for(int i=0;i<input.length;i++)
	  {
		  System.out.println("enter the value of array at the position -> "+i);
		  input[i]=s1.nextInt();
	  }
	  System.out.println("The array before sorting");
	  System.out.println(Arrays.toString(input));
	  for(int i=0;i<input.length-1;i++)
	  {
		  
		  for(int j=i+1;j<input.length;j++)
		  {
			  if(input[i]>input[j])
			  {
				int temp = input[i];
				input[i]= input[j];
				input[j]= temp;
			  }
		  }
		  
	  }
	  System.out.println("The array after sorting");
	  System.out.println(Arrays.toString(input));
	  s1.close();
    }
}