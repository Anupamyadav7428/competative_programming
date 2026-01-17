
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
public class C_2026{
    static boolean solution(int n){
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i * i <= n; i++){
            int sqr=i*i;
            int remaining=n-sqr;
            if(set.contains(remaining)){
                   return true;
                }
                else{
                    set.add(sqr);
            }
        }
        return false;
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int count=0;
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0; i<N; i++){
            if(solution(i)){
                arr.add(i);
                count++;

            }
        }
        System.out.println(count);
        for(int i=0; i<arr.size(); i++){
                System.out.print(arr.get(i) + " ");
        }
    }
}