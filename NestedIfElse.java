package assignments;

public class NestedIfElse 
{

	public static void main(String[] args) 
	{
		int age=10;
		String gender="Male";
        if(age>18)
        {
              if(gender == "Female")
              {
                System.out.println("Female and age is above 18");
              }
              else
              {
                System.out.println("male and age is above 18");
              }
        }
        else
        {
                System.out.println("age is below 18");
        }
        
	}

}
