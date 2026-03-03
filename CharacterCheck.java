import java.util.Scanner;
class CharacterCheck 
{
	public static void vowel(char ch)
	{
		if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
		{
			System.out.println(ch+"is a vowel");
		}else{
			System.out.println(ch+"is a consonent");
	}
	}
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a character:");
		char ch =s.next().charAt(0);
		vowel(ch);
	}
}
