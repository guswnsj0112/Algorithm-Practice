import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        List<Integer> expectedNums = new ArrayList<>();
        
        int N = Integer.parseInt(br.readLine());
        
        for (int i=0; i < N; i++){
            expectedNums.add(Integer.parseInt(br.readLine()));
        }
        
        Collections.sort(expectedNums);
        
        int real = 1;
        long result = 0L;
        for (int num:expectedNums){
            result += Math.abs(num - real);
            real++;
        }
        
        
        bw.write(String.valueOf(result));

        bw.flush();
        bw.close();
        br.close();
    }
}