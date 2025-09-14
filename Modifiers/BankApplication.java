
	import java.util.Scanner;
class BankApplication 
{
	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		BankAccount.bankName="SBI BANK";
		BankAccount.ifsc="UCBA0001220";
		BankAccount.branchName="BHADRAK";
		BankAccount ba1=new BankAccount();
		BankAccount ba2=new BankAccount();
		ba1.accNum=122324232552l;
		ba1.accHName="smruti  ranjan mishra";
		ba1.balance=2000000;
		ba2.accNum=1874787899472l;
		ba2.accHName="jyoti ranjan mishra";
		ba2.balance=1500000;
		String st="yes";
		
		System.out.println("smruti details");
		System.out.println(ba1.balance);
		System.out.println("enter the ammmount  to deposite :");
		ba1.deposite(sc.nextDouble());
		System.out.println("enter the ammount to withdraw:");
		ba1.withdrals(sc.nextDouble());
		System.out.println("enter yes to show your balance:");
		ba1.currentBalance(sc.next(st));
		System.out.println("jyoti details");
		ba2.deposite(sc.nextDouble());
		ba2.withdrals(sc.nextDouble());
		System.out.println("enter yes to show your balance:");
		ba2.currentBalance(sc.next(st));

	}
}