public class Account{
	private int balance;
	private String name
	private int AccountNo;
	public Account(int balance,String name,int AccountNo)
	{this.balance=balance;
	this.name=name;
	this.AccountNo=AccountNo;
	}
	public void deposit(int amount)
	{balance+=amount;}
	public void debit(int amount)
	{balance-=amount;}
}
public void ShowBalance()
{System.out.println("Balance"+this.balance);
}
