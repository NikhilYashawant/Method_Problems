import java.util.Scanner;
class  Greater
{
	public static void greater(){
		Scanner s = new Scanner(System.in);
		System.out.println("Enter two numbers:");
		int a=s.nextInt(),b=s.nextInt();
		System.out.println(a>b?a+"is greater":b+"is greater");
	}
	public static void main(String[] args) 
	{
		greater();
	}
}
