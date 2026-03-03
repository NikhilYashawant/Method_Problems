import java.util.Scanner;
class  EvenOdd
{
	public static void evenodd(){         //called method
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a numbers:");
		int a=s.nextInt();
		System.out.println(a%2==0?a+"is even":a+"is odd");
	}
	public static void main(String[] args) 
	{
		evenodd();  //calling method
	}
}
