public class Box{
	private double height;
	private double width;
	private double length;
	public Box(){
		this.height=1.0;
		this.width=2.0;
		this.length=3.0;
	}
	public Box(double side)
	{this.length=this.width=this.height;}
	public Box(double height,double length,double width)
	{this.height=height;
	this.length=length;
	this.width=width;
	}
	public double  getArea()
	
	{
		return this.height*this.length*this.width;
	}
}
		