class Bank
{
	public static void main(String[] args) 
	{
		Customer c1=new Customer();
		Customer c2=new Customer();

//initializing c1 instance with HK Accounts
       
		c1.accNum=20750110031827L;
	    c1.bankName="UCO BANK";
	    c1.branchName="CUTTACK";
	    c1.ifsc="UCBA0002075";
	    c1.accHName="HK";
	    c1.balance=30450.75;
	    c1.mobile[0]=8328920287l;
	    c1.mobile[1]=9776566111l;
		


////initializing c2 instance with BK Accounts
		c2.accNum=20750110041837L;
	    c2.bankName="SBI BANK";
	    c2.branchName="BALASORE";
	    c2.ifsc="SBI0003075";
	    c2.accHName="BK";
	    c2.balance=40450.75;
	    c2.mobile[0]=9124044201l;
	    c2.mobile[1]=6370656189L;


        System.out.println("\nAccount datails of HK");
        System.out.println(" c1.accNum\t: "+ c1.accNum);
        System.out.println(" c1.bankName\t: "+ c1.bankName);
        System.out.println(" c1.branchName\t: "+ c1.branchName);
        System.out.println(" c1.ifsc\t: "+ c1.ifsc);
        System.out.println(" c1.accHNum\t: "+ c1.accHName);
        System.out.println(" c1.balance\t: "+ c1.balance);
        System.out.println(" c1.mobile[0]\t: "+ c1.mobile[0]);
        System.out.println(" c1.mobile[1]\t: "+ c1.mobile[1]);

		System.out.println("\nAccount datails of BK");
        System.out.println(" c2.accNum\t: "+ c2.accNum);
        System.out.println(" c2.bankName\t: "+ c2.bankName);
        System.out.println(" c2.branchName\t: "+ c2.branchName);
        System.out.println(" c2.ifsc\t: "+ c2.ifsc);
        System.out.println(" c2.accHNum\t: "+ c2.accHName);
        System.out.println(" c2.balance\t: "+ c2.balance);
        System.out.println(" c2.mobile[0]\t: "+ c2.mobile[0]);
        System.out.println(" c2.mobile[1]\t: "+ c2.mobile[1]);
        
        
	}
}
