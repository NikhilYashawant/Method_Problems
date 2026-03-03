import java.util.Scanner;
class  Smaller
{
	public static void smaller(){         //called method
		Scanner s = new Scanner(System.in);
		System.out.println("Enter two numbers:");
		int a=s.nextInt(),b=s.nextInt();
		System.out.println(a<b?a+"is smaller":b+"is smaller");
	}
	public static void main(String[] args) 
	{
		smaller();  //calling method
	}
}
