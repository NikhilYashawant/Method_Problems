import java.util.Scanner;
class  Even_Odd
{
	public static void evenodd(int n)
	{
		System.out.println(n%2==0?n+"is even":n+"is odd");
	}
	
	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter two numbers:");
		int n=s.nextInt();
		evenodd(n);
	}
}
