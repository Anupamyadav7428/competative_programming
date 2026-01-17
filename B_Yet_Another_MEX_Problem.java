
import java.util.ArrayList;
import java.util.Scanner;

public class B_Yet_Another_MEX_Problem{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            ArrayList<Integer> arr=new ArrayList<>();
            for(int i=0; i<n; i++){
                arr.add(sc.nextInt());
            }
            
            int times=n-k+1;
            int max=Integer.MIN_VALUE;
            while(times!=0){
                for(int i=0; i<(n-k+1); i++){
                    int left=i;
                    int right=left+k;
                    for(int j=left; j<=right; j++){
                        max=Math.max(arr.get(j), max);
                    }
                    arr.remove(max);
                    break;

                }
            }
            System.err.println(max);

        }
    }
}