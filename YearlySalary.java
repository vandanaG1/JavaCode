package assignments;

import java.util.Scanner;

public class YearlySalary 
{

	public static void main(String[] args) 
	{
		Scanner s1 = new Scanner(System.in);
		System.out.println("enter the monthly salary of a person->");
        Double monthlysalary = s1.nextDouble();
        Double annualsalary = 12*monthlysalary;
        System.out.println("the annual salary of a person is->");
        System.out.println(annualsalary);
        s1.close();
	}

}
