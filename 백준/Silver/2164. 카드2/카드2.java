import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        Deque<Integer> cards = new ArrayDeque<>();
        
        int n = Integer.parseInt(br.readLine());
        
        for (int i = 0; i < n; i++){
            cards.addLast(i+1);
        }
        
        
        while (cards.size() > 1) {
            // 카드 버리기
            cards.remove();
            // 카드 이동하기
            cards.addLast(cards.pollFirst());
            
                 
        }
        bw.write(String.valueOf(cards.peekFirst()));
        
        bw.flush();
        bw.close();
        br.close();
    }
}