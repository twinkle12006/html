


public class Multi2 extends Thread{
	public void run()
	{
		for(int i=0;i<100;i++)
		{
			System.out.println(i+"$");
		}
		System.out.println(Thread.currentThread().getName()+ "has been completed");
	}
}
