import java.util.Scanner;
public class For2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter N:");
		int N=sc.nextInt();

		System.out.println("Enter M:");
		int M=sc.nextInt();
		
		for(int i=N;i<=M;i++){
			int R=0;
			for(int j=1;j<=i;j++){
				if(i%j==0){
					R++;
				}
			}
		if(R==2){
			System.out.println("it is prime:"+i);
		}
	
		}
		

	}
}
