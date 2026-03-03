import java.util.Scanner;
class CountofDigit{
    public static int count(int n)
    {
        int count=0;
        while(n!=0){
            count++;
            n/=10;
        }
            return count;
    }
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=s.nextInt();
        System.out.println(count(n));
        s.close();
    }
}