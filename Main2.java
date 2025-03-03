import java.io.*;
public class Main2{
	public static void main(String[] args)throws IOException
	{
		User user=new User("gajula siri chandana","siri@2006");
		user.Display();
		FileOutputStream fos=new FileOutputStream("shresh.ser");
		ObjectOutputStream out=new ObjectOutputStream(fos);
		out.writeObject(user);
		fos.close();
		out.close();
	}
}