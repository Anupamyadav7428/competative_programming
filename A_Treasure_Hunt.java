
import java.util.Scanner;

public class A_Treasure_Hunt {
    public static String DigTreasure(long x, long y, long a) {
        long target=a+1;
        long rem = target % (x + y);

        if (rem == 0) return "YES";     // K finishes
        if (rem <= x) return "NO";      // B finishes
        return "YES";

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n-- > 0) {
            long x = sc.nextInt();
            long y = sc.nextInt();
            long a = sc.nextInt();
            String ans = DigTreasure(x, y, a);
            System.out.println(ans);
        }
        sc.close();

    }

}
