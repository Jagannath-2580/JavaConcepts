import java.util.Scanner;
class  SwitchCase01
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter number:");
		double a=sc.nextInt();
		System.out.print("Enter number:");
		double b=sc.nextInt();

        System.out.print("Enter Operation:");
		int operation=sc.nextInt();

		double result=operation;


		switch(operation) {
			case 1:
				System.out.println(result= a+b);
			    break;
            case 2:
				System.out.println(result= a - b);
			    break;	
			case 3:
				System.out.println(result= a*b);
			    break;
		    case 4:
				System.out.println(result= a/b);
			    break;
			case 5:
				System.out.println(result= a%b);
			    break;
			default:
				System.out.println("enter invalid number");

			    
		}
		System.out.print("Result is:"+result);

	}
}
