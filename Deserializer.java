import java.io.*;
public class Deserializer{
public static void main(String[] args) throws IOException,FileNotFoundException,ClassNotFoundException
{
   FileInputStream FileIn=new FileInputStream("C:\\JavaInternal\\shresh.ser");
   ObjectInputStream in=new ObjectInputStream(FileIn);
   User user=(User)in.readObject();
   System.out.println("name"+user.name);
   System.out.println("id"+user.id);
   in.close();
   FileIn.close();
}
}