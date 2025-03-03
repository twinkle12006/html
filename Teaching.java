public class Teaching extends Employee{
	private String subject;
	private String position;
	public Teaching(String name,int id,String subject,String position)
	{
		super(name,id);
		this.subject=subject;
		this.position=position;
	}
	public void Display()
	{
		System.out.println(this.getName()+"of id"+this.getId()+"of subject"+this.subject+"is of position"+this.position);
	}
}
