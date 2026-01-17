
import java.util.Scanner;

public class A_Carnival_Wheel{
    static int gcd(int a, int b){
        if(a<b) gcd(b, a);
        if(b==0){
            return a;
        }
        return gcd(b, a%b);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        while(n-->0){
            int l=sc.nextInt();
            int a=sc.nextInt();
            int b=sc.nextInt();
            int g=gcd(a, b);
            int prize=a + ((l - 1 - a) / g) * g;
            System.out.println(prize);
            
        }
        sc.close();

        
    }

}