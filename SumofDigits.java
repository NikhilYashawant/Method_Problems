import java.util.Scanner;
class SumofDigits{
    public static int sum(int n)
    {
        int sum=0;
        while(n!=0){
           int last=n%10;
           sum=sum+last;
           n/=10;
        }
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter two number:");
        int n=s.nextInt();
        System.out.println(sum(n));
        s.close();
    }
}