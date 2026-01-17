
import java.io.BufferedReader;
import java.io.InputStreamReader;

class A_Domino_Disaster{
    
    public static  int main(String[] args) throws Exception {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st=new StringTokenizer(br.readLine());
        int t=Integer.parseInt(br.readLine());
        while(t-->0){
            int n=Integer.parseInt(br.readLine());
            String s=br.readLine();
            String ans="";
            for(int i=0; i<s.length(); i++){ 
                if(s.charAt(i)=='U'){
                    ans+='D';
                }
                else if(s.charAt(i)=='D'){
                    ans+='U';
                }
                else{
                    ans+=s.charAt(i);
                }
            }
            System.out.println(ans);
            


        }
        return -1;
    }
}