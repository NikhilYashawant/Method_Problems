import java.util.Scanner;
public class StrongNumber {
    public static int factorial(int n){
        int fact = 1;
        for(; n > 1; n--) {
            fact = fact * n;
        }
        return fact;
    }  
    public static int sum(int n){
        int sum=0;
        while(n!=0){
            int last=n%10;
            sum=sum+factorial(last);
            n=n/10;
        }
        return sum;
    }  
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n =s.nextInt();
        String res=sum(n)==n?n+"is a strong number":n+"is not strong number";
        System.out.println(res);
        s.close();
    }                                //145
}                                  //1! 4! 5!
                                    // 1 + 12 + 125
                                    //14}
