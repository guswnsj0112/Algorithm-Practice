import java.io.*;
import java.util.*;

public class Main{
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        Deque<Integer> dq = new ArrayDeque<>();
        int N = Integer.parseInt(br.readLine());
        
        for (int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            
            switch (command) {
                case "push":
                    dq.addLast(Integer.parseInt(st.nextToken()));
                    break;
                case "front":
                    if (!dq.isEmpty()){
                        bw.write(String.valueOf(dq.peekFirst()));
                    } else{
                        bw.write(String.valueOf(-1));
                    }
                    bw.newLine();
                    break;
                case "back":
                    if (!dq.isEmpty()){
                        bw.write(String.valueOf(dq.getLast()));
                    } else{
                        bw.write(String.valueOf(-1));
                    }
                    bw.newLine();
                    break;
                case "size":
                    bw.write(String.valueOf(dq.size()));
                    bw.newLine();
                    break;
                case "pop":
                    if (!dq.isEmpty()){
                        bw.write(String.valueOf(dq.pollFirst()));
                    } else{
                        bw.write(String.valueOf(-1));
                    }
                    bw.newLine();
                    break;
                case "empty":
                    if (dq.isEmpty()){
                        bw.write(String.valueOf(1));
                    } else{
                        bw.write(String.valueOf(0));
                    }
                    bw.newLine();
                    break;
            }
            
        }
        bw.flush();
        bw.close();
        br.close();
    }
}