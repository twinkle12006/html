import java.io.*;
public class FileReader{
	public static void main(String[] args)
	{
		try(FileReader Read=new FileReader("FileReader.java")){
			int character=-1;
			while((character=Read.read())!=-1)
			{
				System.out.println((char)character);
			}
		}
		catch(IOException e)
		{System.out.println(e.printStackTrace);
		}
		finally{
			System.out.println("program executed");
		}
	}
}
