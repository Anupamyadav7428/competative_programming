
import java.util.Scanner;

public class A_2_n_2_n {
    static  int computePower(int n){
        if(n==0){
            return 1;
        }
        int half=computePower(n/2);
        if(n%2==0){
            return half*half;
        }
        return 2*half*half;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        int val=computePower(t);
        int mul=2*t;
        System.out.println(val-mul);
    }
}