import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        Map<String, Integer> hm = new HashMap<>();
        List<String> result = new ArrayList<>();
        
        int N = Integer.parseInt(br.readLine());
        int maxCount = 0;
        for (int i = 0; i < N; i++){
            String bookTitle = br.readLine();
            hm.put(bookTitle, hm.getOrDefault(bookTitle,0)+1);
            if (hm.get(bookTitle) >= maxCount){
                maxCount = hm.get(bookTitle);
            }
        }
        
        
        for (String bookKey: hm.keySet()){
            if (hm.get(bookKey) == maxCount){
                result.add(bookKey);
            }
        }
        
        Collections.sort(result);
        bw.write(result.get(0));
        
        
        bw.flush();
        bw.close();
        br.close();
        
    }
}