import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        
        List<Integer> stack = new ArrayList<>();
        
        
        int N = Integer.parseInt(br.readLine());
        
        for (int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String method = st.nextToken();
            int stackSize = stack.size();
            
            if  (method.equals("push")){
                 stack.add(Integer.parseInt(st.nextToken()));
            } else if (method.equals("top")){
                 if (stackSize == 0){
                    bw.write(String.valueOf(-1));
                     bw.write("\n");
                } else {
                    bw.write(String.valueOf(stack.get(stackSize - 1)));
                     bw.write("\n");
                }
            }
            else if (method.equals("size")){
                bw.write(String.valueOf(stackSize));
                bw.write("\n");
            }
            else if (method.equals("pop")){
                
                if (stackSize == 0){
                    bw.write(String.valueOf(-1));
                    bw.write("\n");
                } else {
                    bw.write(String.valueOf(stack.get(stackSize - 1)));
                    bw.write("\n");
                    stack.remove(stackSize-1);
                }
                
            }
            else if (method.equals("empty")){
                if (stackSize == 0){
                    bw.write(String.valueOf(1));
                    bw.write("\n");
                } else {
                    bw.write(String.valueOf(0));
                    bw.write("\n");
                }
              
            }
        }
        
        
       
        bw.flush();
        bw.close();
        br.close();
    }
}