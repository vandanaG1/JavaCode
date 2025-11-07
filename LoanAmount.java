package assignments;

import java.util.Scanner;

public class LoanAmount 
{

	public static void main(String[] args) 
	{
		/* WAP to calculate the the total amount to be paid by the customer:
		If he has taken 1Million(10 Lacks) Loan
		for 5 Years
		with 16% intrest per year
		using scanner class*/
		Scanner s1 = new Scanner(System.in);
		System.out.println("enter the loan amount->");
        Double loan = s1.nextDouble();
        
        System.out.println("enter the interest percent->");
        int interest = s1.nextInt();
      
        
        System.out.println("enter the number of years->");
        int years = s1.nextInt();
        
        Double totalamount = (loan+(loan*interest*years)/100);
        System.out.println("the total loan amount to be paid->");
        System.out.println(totalamount);
        s1.close();
	}

}
