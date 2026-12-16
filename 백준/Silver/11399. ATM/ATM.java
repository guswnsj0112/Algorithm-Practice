import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        List<Integer> al = new ArrayList<>();
        
        int N = Integer.parseInt(br.readLine());
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            al.add(Integer.parseInt(st.nextToken()));
        }
        Collections.sort(al);
        
        int sum = 0;
        int totalSum = 0;
        for (int a:al){
            sum += a;
            totalSum += sum;
        }
        bw.write(String.valueOf(totalSum));        
        bw.flush();
        bw.close();
        br.close();
        
    }
}