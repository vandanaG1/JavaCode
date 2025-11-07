package assignments;

public class ContinueKeyword 
{

	public static void main(String[] args) 
	{
		//WAP to create a continue keyword print numbers from 1 to 10 skip 7
		for(int i=1;i<=10;i++)
		{
			if(i==7)
			{
				continue;
			}
			System.out.println(i);
		}

	}

}
