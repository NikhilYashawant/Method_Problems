
import java.util.Scanner;
public class DisariumNumber {
    public static int count(int n){
        int count=0;
        while(n!=0){
            count++;
            n=n/10;
        }
        return count;
    }

    public static int power(int base, int exp){
        int pow=1;
        for(int i=1;i<=exp;i++){
            pow=pow*base;
        }
        return pow;
    }

    public static int sum(int n){
        int sum=0, exp=count(n);
        while(n!=0){
            int base=n%10;
            sum=sum+power(base,exp--);
            n/=10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = s.nextInt();
        String res=sum(n)==n?n+"is a Diserium number":n+"is not Diserium number ";
        System.out.println(res);
        s.close();
    }
}



