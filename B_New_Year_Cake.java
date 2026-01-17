
import java.util.Scanner;

public class B_New_Year_Cake {

    static int countLayers(long a, long b, boolean isWhite) {
        int layers = 0;
        int size = 1;
        while (true) {
            if(isWhite){
                if(a<size) break;
                a-=size;
            }
            else{
                if(b<size) break;
                b-=size;
            }
            isWhite=!isWhite;
            size=2*size;
            layers++;
        }
        return layers;
    }

    static int isValid(long a, long b) {
        int case1 = countLayers( a,  b, true);
        int case2 = countLayers( a , b, false);
        return Math.max(case1, case2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long a = sc.nextInt();
            long b = sc.nextInt();
            System.out.println(isValid(a, b));
        }
    }
}
