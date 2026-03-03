import java.util.Scanner;
public class GreatestNum {
    public static int greater(int a, int b, int c)
    {
        int greatest = (a > b) ? (a > c ? a : c) : (b > c ? b : c);
        System.out.println(greatest + " is greater");
        return greatest;
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter 3 numbers");
        int a=s.nextInt(),b=s.nextInt(),c=s.nextInt();
        greater(a,b,c);
    }
}
