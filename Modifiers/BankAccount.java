
class BankAccount
{
	static String bankName;
	static String ifsc;
	static String branchName;
	long accNum;
	String accHName;
	double balance;
	void deposite(double dep)
	{
		double  totalAmount=balance+dep;
		System.out.println(dep +"amount is deposited in your account");
		balance = totalAmount;
		System.out.println("available balanace now : "+balance);
	}
	void withdrals(double with)
	{
		double  totalAmount=balance-with;
		System.out.println(with+"amount withdrawn from your account");
		balance = totalAmount;
		System.out.println("available balanace now : "+balance);
	}
	void currentBalance(String st)
	{
		System.out.println("balance : "+balance);
	}
}