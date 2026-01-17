import java.io.*;
import java.util.*;

class Eko {

    static boolean canAllowed(int mid, int[] arr, int required) {
        long sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>mid){
                sum += (arr[i] - mid);
            }
        }
        if (sum >=required) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int max = Integer.MIN_VALUE;
        
        for (int j = 0; j < n; j++) {
            max = Math.max(max, arr[j]);
        }
        int low = 0;
        int high = max;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canAllowed(mid, arr, m) == true) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(high);
    }
}
