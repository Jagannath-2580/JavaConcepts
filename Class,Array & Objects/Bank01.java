class Bank01 {
	public static void main(String[] args) {

		BankAccount acc1 = new BankAccount();
		BankAccount acc2 = new BankAccount();

	
		
		acc1.bankName	= "HDFC";
		acc1.branchName = "Ameerpet";
		acc1.ifsc		= "HD123AM";
		acc1.accNum		= 1234;
		acc1.accHName	= "HK";
		acc1.balance	= 9999999;
		//acc1.mobile	= 9010454584L;	 //CE: i c t
		//acc1.mobile[0]= 9010454584L;	 //RE: NPE
		//acc1.mobile	= {9010454584L, 9010454585L}; //CE:i s e
		acc1.mobile	= new long[]{9010454584L, 9010454585L}; 


		acc2.bankName	= "HDFC";
		acc2.branchName = "Ameerpet";
		acc2.ifsc		= "HD123AM";
		acc2.accNum		= 5678;
		acc2.accHName	= "BK";
		acc2.balance	= 8999999;
		acc2.mobile		= new long[]{8010454584L, 8010454585L}; 

		System.out.println("\nacc1 details");
		System.out.println("  acc1.bankName\t\t: "	+ acc1.bankName);
		System.out.println("  acc1.branchName\t: "	+ acc1.branchName);
		System.out.println("  acc1.ifsc\t\t: "		+ acc1.ifsc);
		System.out.println("  acc1.accNum\t\t: "	+ acc1.accNum);
		System.out.println("  acc1.accHName\t\t: "	+ acc1.accHName);
		System.out.println("  acc1.balance\t\t: "	+ acc1.balance);
		System.out.println("  acc1.mobile\t\t: "	+ acc1.mobile);
		System.out.println("  acc1.mobile\t\t: "	+ java.util.Arrays.toString(acc1.mobile));

		System.out.println("\nacc2 details");
		System.out.println("  acc2.bankName\t\t: "	+ acc2.bankName);
		System.out.println("  acc2.branchName\t: "	+ acc2.branchName);
		System.out.println("  acc2.ifsc\t\t: "		+ acc2.ifsc);
		System.out.println("  acc2.accNum\t\t: "	+ acc2.accNum);
		System.out.println("  acc2.accHName\t\t: "	+ acc2.accHName);
		System.out.println("  acc2.balance\t\t: "	+ acc2.balance);
		System.out.println("  acc2.mobile\t\t: "	+ acc2.mobile);
		System.out.println("  acc2.mobile\t\t: "	+ java.util.Arrays.toString(acc2.mobile));

	}
}
