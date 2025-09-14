import java.util.Scanner;
class Prime1
{
	public static void main(String[] args) 
	{
		System.out.println("Enter num:n");
        Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();

		//System.out.println("Enter num:p");
	    //int p=sc.nextInt();
		int p=20;
	    int m=0;
	
	    for(int i=n;i<=p;i++) {
		   if(n%i==0){
			   m++;
		   }
	    }if(m==2 && p>=n){
			System.out.println("it is prime");
		}else{
			System.out.println("it is non-prime");
	    }

	}
}
