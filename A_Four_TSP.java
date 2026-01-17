
import java.util.ArrayList;
import java.util.Scanner;

class A_Four_TSP{
    public static void main(String[] args) {
        ArrayList<Integer>[] graph=new ArrayList[4];
        for(int i=0; i<4; i++){
            graph[i]=new ArrayList<>();
        }
        for (int i = 0; i <4; i++) {
            for(int j=0; j<4; j++){
                if(i!=j){
                    graph[i].add(j);
                }
            }
            
        }
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        
    }
}