import java.util.Scanner;
class Pr2 
{
	public static void main(String[] args) {
		int age;
		System.out.println("Enter your age:");
		
		Scanner r=new Scanner(System.in);
		age=r.nextInt();

		if(age<=18){
          System.out.println("You are eligible for Vote.");
		}
		else{
		  System.out.println("you can not vote.");
		}
	}
}
