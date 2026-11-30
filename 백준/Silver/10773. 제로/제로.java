import java.util.*;
import java.io.*;

public class Main{
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        List<Integer> nums = new ArrayList<>();
        int totalMoney = 0;
        
        int K = Integer.parseInt(br.readLine());
        for (int i = 0; i < K; i++){
            int num = Integer.parseInt(br.readLine());
            
            if (num == 0){
               nums.remove(nums.size() - 1);
            } else{
                nums.add(num);
            }
        }
        
        for (int num:nums){
            totalMoney += num;
        }
        
        bw.write(String.valueOf(totalMoney));
        
        bw.flush();
        bw.close();
        br.close();
    }
}