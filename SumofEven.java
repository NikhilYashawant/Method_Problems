import java.util.Scanner;
class SumofEven{
    public static int sum(int a, int b)
    {
        int sum=0;
        while(a<b){
            if(a%2==0)
            sum=sum+a;
        a++;
        }
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter two number:");
        int a=s.nextInt(),b=s.nextInt();
        System.out.println(sum(a,b));
        s.close();
    }
}