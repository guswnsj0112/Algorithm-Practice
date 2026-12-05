import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        Set<String> hs = new HashSet<>();
         List<String> list = new ArrayList<>();
       
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        for (int i =0; i<N; i++){
            hs.add(br.readLine());
        }
        
        for (int j =0; j<M; j++){
            String name = br.readLine();
            if (hs.contains(name)){
                list.add(name);
            }
        }
        
        Collections.sort(list);
        bw.write(String.valueOf(list.size()));
        bw.newLine();
        
        for (String a:list){
            bw.write(a);
            bw.newLine();
        }
        
        bw.flush();
        bw.close();
        br.close();
    }
}