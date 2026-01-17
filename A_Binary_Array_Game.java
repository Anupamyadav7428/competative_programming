
import java.util.Scanner;

public class A_Binary_Array_Game{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0; i<n; i++){
                arr[i]=sc.nextInt();
            }
            int countZero=0;
            int countOnes=0;
            for(int i=0; i<arr.length; i++){
                if(arr[i]==0){
                    countZero++;
                }
                else{
                    countOnes++;
                }
            }
            if(countZero>countOnes){
                System.out.println("Bob");
            }
            else{
                System.out.println("Alice");
            }

        }
    }
}