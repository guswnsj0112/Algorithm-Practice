import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        List<Integer> al = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        for (int i = 0; i < N; i++){
            dq.add(i+1);
        }
        
        
        while(!dq.isEmpty()){
            for (int i = 0; i < M-1; i++){
                dq.addLast(dq.pollFirst());
            }
            al.add(dq.pollFirst());
        }
        
        bw.write("<");
        
        for(int i= 0; i < al.size(); i++){
            
            if (i > 0){
                bw.write(", ");
            }
            bw.write(String.valueOf(al.get(i)));
        }
        bw.write(">");
        
        
        bw.flush();
        bw.close();
        br.close();
    }
}