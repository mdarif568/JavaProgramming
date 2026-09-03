package day5;

public class WhileLoopWithoutCondition {

	public static void main(String[] args) 
	{
		int i=1;
		while(true)
		{
			System.out.println(i+" Hello");
			i++;
			if(i==100)
			{
				break;
			}
		}

	}

}
