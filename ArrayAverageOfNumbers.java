package assignments;
import java.util.Arrays;
import java.util.Scanner;
public class ArrayAverageOfNumbers 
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
	  System.out.println("The array of numbers");
	  System.out.println(Arrays.toString(input));
	  double sum =0;
	  for(int i=0;i<input.length;i++)
	  {
		  sum = sum+input[i];
		  
	  }
	  double average = sum/input.length;
	  System.out.println("The sum is -> "+ sum);
	  System.out.println("The average is -> "+ average);
	  s1.close();
    }
}
