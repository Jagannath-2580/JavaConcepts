import java.util.Scanner;
class Smruti 
{
	public static void main(String [] args){
		Scanner sc =new Scanner(System.in);
		System.out.println("enter thr no:");
		int n=sc.nextInt();
		int m=0;
		for(int i=1;i<=n;i++){
			if(n%i==0){
				m++;
			}
		}if(m==2){
			System.out.println("this is a prime no");
		}
		else{
			System.out.println("not a prime no");
		}
	}
}
