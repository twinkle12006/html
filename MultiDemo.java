public class MultiDemo implements Runnable{
	private final char ch;
	public MultiDemo(char ch)
	{this.ch=ch;}
	public void run(){
	for(int i=0;i<1000;i++)
	{
		System.out.println(i+"  "+ch);
	}
	System.out.println(Thread.currentThread().getName()+"task is done");
}
}
