
import java.util.Scanner;

public class A_Yes_or_Yes{

    static String solution(String s){
        if(s.length()==1){
            return "YES";
        }
        if(s.length()==2){
            char first=s.charAt(0);
            char second=s.charAt(1);

            if(first=='Y' && second=='Y'){
                return "NO";
            }
            return "YES";
        }
        char first =s.charAt(0);
        char second=s.charAt(1);
        if((first=='Y' && second=='N') || (first=='N' && second=='Y')){
                
                return solution("Y"+s.substring(2));
        }
        else if(first=='N' && second=='N'){
            return  solution("N"+s.substring(2));
        }
        return "NO";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine(); 
        while(n-->0){
            String s=sc.nextLine();
            String ans=solution(s);
            System.out.println(ans);
        }
        sc.close();
    }
}