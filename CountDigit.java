import java.util.Scanner;
class  CountDigit
{
	public static void count(int n)
	{
		int count=0;
		while(n!=0){
			count++;
			n/=10;
		}
		System.out.println(count);
	}
	
	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a numbers:");
		int n=s.nextInt();
		count(n);
	}
}
