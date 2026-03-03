import java.util.Scanner;
class SumofOddNum{
    public static int sum(int n)
    {
        int sum=0;
        for(int i=1;i<=n;i++){
            if(i%2==1)
            sum=sum+i;
        }
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=s.nextInt();
        System.out.println(sum(n));
        s.close();
    }
}