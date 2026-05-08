import java.io.*;
import java.util.*;
public class Code1 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine();

        String[] parts = line.split(" ");
        int[] arr = new int[parts.length];

        for(int i=0 ; i< parts.length ; i++){
            arr[i] = Integer.parseInt(parts[i]);
        }

        StringTokenizer st = new StringTokenizer(br.readLine());

        int l = Integer.parseInt(st.nextToken())-1;
        int r = Integer.parseInt(st.nextToken())-1;



       int  ans = 0;

        for(int j=l ; j<=r ; j++){

            ans += (j-l+1) * arr[j];

        }

        System.out.println(ans);







    }
}
