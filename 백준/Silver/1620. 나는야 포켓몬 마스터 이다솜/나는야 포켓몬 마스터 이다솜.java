import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Map<Integer, String> poketmons = new HashMap<>();
        Map<String, Integer> poketmonsStringKey = new HashMap<>();
        
        // 포켓몬 수
        int N = Integer.parseInt(st.nextToken());
        
        // 문제 수
        int M = Integer.parseInt(st.nextToken());
        
        for (int i = 0 ; i < N ; i++){
            String poketmon = br.readLine();
            poketmons.put(i+1, poketmon);
            poketmonsStringKey.put(poketmon, i+1);
        }
        
        // 문제 적어봅시다잉
        for (int j = 0; j < M; j++){
            String query = br.readLine();
            
            if (Character.isDigit(query.charAt(0))){
                int number = Integer.parseInt(query);
                bw.write(poketmons.get(number));
                bw.newLine();
            } else{
                bw.write(String.valueOf(poketmonsStringKey.get(query)));
                bw.newLine();
            }
        }
        
        
        bw.flush();
        bw.close();
        br.close();
    }
}