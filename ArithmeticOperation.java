import java.util.Scanner;
class ArithmeticOperation
{
	public static void add(int a, int b)
	{
		System.out.println(a+"+"+b+"="+(a+b));
	}
	public static void sub(int a, int b)
	{
		System.out.println(a+"-"+b+"="+(a-b));
	}
	public static void mul(int a, int b)
	{
		System.out.println(a+"*"+b+"="+(a*b));
	}
	public static void div(int a, int b)
	{
		System.out.println(a+"/"+b+"="+(a/b));
	}
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter 2 numbers:");
		int a=s.nextInt(),b=s.nextInt();
		add(a,b);
		sub(a,b);
		mul(a,b);
		div(a,b);
	}
}