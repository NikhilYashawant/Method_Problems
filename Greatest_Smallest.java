import java.util.Scanner;
class  Greatest_Smallest
{
	public static void greater(int a, int b)
	{
		System.out.println(a>b?a+"is greater":b+"is greater");
	}
	public static void smaller(int a, int b)
	{
		System.out.println(a<b?a+"is smaller":b+"is smaller"); 
		
	}
	
	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter two numbers:");
		int a=s.nextInt(),b=s.nextInt();
		greater(a,b);
		smaller(a,b);
	}
}
