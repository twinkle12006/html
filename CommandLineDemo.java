public class CommandLineDemo{
	public static void main(String[] args)
	{
		int sum=0;
		try{
			for(String arg:args)
			{
				sum+=Integer.parseInt(arg);
				
			}
			System.out.println("sum: "+sum);
		}
		catch(NumberFormatException e)
		{
			System.out.println("is not valid");
		}
	}
}
