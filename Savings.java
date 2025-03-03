public class Savings extends Account{
	public Savings(int balance,String name,int AccountNo)
	{super(balance,name,AccountNo);}
	public void interestRate(int rate)
	{
		balance+=rate*balance/100;
		
	