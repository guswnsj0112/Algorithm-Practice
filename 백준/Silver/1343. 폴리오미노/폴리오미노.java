import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        char[] board = br.readLine().toCharArray();
        String[] arr1 = {"AAAA", "BB"};
        

        List<Integer> points = new ArrayList<>();

        int xCount = 0;
        for (int i = 0; i < board.length; i++) {
            xCount++;
            if (board[i] == '.') {
                xCount--;
                points.add(xCount);
                points.add(i);
                xCount = 0;
            }
        }
        points.add(xCount);
        
        
        StringBuilder answer = new StringBuilder();

for (int i = 0; i < points.size(); i++) {
    if (i % 2 == 1) {
        answer.append('.');
        continue;
    }

    int count = points.get(i);
    if (count % 2 == 1) {
        bw.write("-1");
        bw.flush();
        return;
    }

    for (int j = 0; j < count / 4; j++) {
        answer.append(arr1[0]); // AAAA
    }
    if (count % 4 == 2) {
        answer.append(arr1[1]); // BB
    }
}

bw.write(answer.toString());
        
        
        
        
        
        

        bw.flush();
        bw.close();
        br.close();
    }
}