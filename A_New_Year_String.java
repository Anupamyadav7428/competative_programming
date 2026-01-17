
import java.util.Scanner;

public class A_New_Year_String {

    static boolean isValid(String s) {
        String matching = "2025";
        String notMatching = "2026";
        if(s.contains(matching) && s.contains(notMatching)){
            return false;
        }
        else if(!s.contains(matching)){
            return false;
        }
        
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            sc.nextLine();   
            String s=sc.nextLine();
            if (isValid(s)) {
                System.out.println("1");
            }
            else{
                System.out.println("0");
            }
        }
    }
}
