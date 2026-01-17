import java.util.Scanner;

public class B_Ashmal{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            String [] arr=new String[n];
            for(int i=0; i<n; i++){
                arr[i]=sc.next();
            }
            String str="";
            for(int i=0; i<n; i++){
                String s=arr[i];
                String start=str+s;
                String last=s+str;
                if(start.compareTo(last)>0){
                    str=last;
                }
                else{
                    str=start;
                }
            }
            System.out.println(str);
        }
    }
}