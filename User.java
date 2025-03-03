import java.io.*;
public class User implements Serializable 
{
	 String name;
	 String id;
	public User(String name,String id)
	{this.name=name;
	this.id=id;
	}
	public void Display()
	{
		System.out.println(name+"has a password:"+id);
	}
}
	
	