
import java.util.ArrayList;
import java.util.Scanner;

public class C_First_or_Second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            ArrayList<Long> a=new ArrayList<>();
            // long a[] = new long[n];
            for (int i = 0; i < n; i++) {
                a.add(sc.nextLong());
            }
            long sumAbs = 0;
            long minAbs = Long.MAX_VALUE;

            while(a.size()>1){
                long absVal = Math.abs(a.get(0));
                long absVal2 =Math.abs(a.get(1));
                long a1=0;
                long a2=0;
                if(absVal>absVal2){
                    a1=sumAbs+absVal;
                }
                else{
                    a2=sumAbs+absVal2;
                }
                if(a1>a2){
                    sumAbs+=a1;
                    a.remove(0);
                }
                else{
                    sumAbs+=a2;
                    a.remove(1);
                }
            }
            // long result = sumAbs - minAbs;
            System.out.println(sumAbs);

        }
        sc.close();
    }
}
