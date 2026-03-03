import java.util.Scanner;
class  PrintDigit
{
	public static void print(int n)
	{
		while(n!=0){
		int last=n%10;
		System.out.println(last);
		n/=10;
	}
	}
	
	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a numbers:");
		int n=s.nextInt();
		print(n);
	}
}
