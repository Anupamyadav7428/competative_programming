import java.util.*;
public class AElFucho{

    public static void main(String [] args){

        try (Scanner sc = new Scanner(System.in)) {
            int t=sc.nextInt();
            while(t-->0){
                long n=sc.nextLong();
                long matches=2*(n-1);
                System.out.println(matches);
            }
        }

    }
}