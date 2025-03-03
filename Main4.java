public class Main4{
	public static void main(String[] args)
	{
		MultiDemo p1=new MultiDemo('*');
		MultiDemo p2=new MultiDemo('@');
		MultiDemo p3=new MultiDemo('&');
		Thread t1=new Thread(p1);
		Thread t2=new Thread(p2);
		Thread t3=new Thread(p3);
		t1.setPriority(10);
		t2.setPriority(1);
		t1.start();
		t2.start();
		t3.start();
	}
}