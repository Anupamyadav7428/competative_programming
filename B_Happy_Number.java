
import java.util.HashSet;
import java.util.Scanner;

public class B_Happy_Number{
    static int solution(int n, HashSet<Integer> seen){
        if(n==1 ){
            return 1;
        }
        if(seen.contains(n)) return 0; // cycle detected

        seen.add(n);
        int powSum=0;
        while(n!=0){
            int val=n%10;
            powSum+=val*val;
            n=n/10;
        }
        return solution(powSum, seen);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        HashSet<Integer> seen=new HashSet<>();
        if(solution(n, seen)==1){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}