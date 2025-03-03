public class CustomException{
	public static void main(String[] args)throws AgeLessThanZeroException
	{ ValidAge(-1);}
	private static void ValidAge(int Age)throws AgeLessThanZeroException
	{throw new AgeLessThanZeroException("oh no!",new RuntimeException());}
}