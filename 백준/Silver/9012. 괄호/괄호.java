import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            Boolean isValid = true;
            int VPSCount = 0;
            String str = br.readLine();
            for (int j = 0; j < str.length(); j++) {
                char a = str.charAt(j);
                if (a == '(') {
                    VPSCount++;
                } else if (a == ')') {
                    VPSCount--;
                }

                if (VPSCount < 0) {
                    isValid = false;
                    break;
                }
            }

            if (isValid && VPSCount == 0) {
                bw.write("YES");
            } else {
                bw.write("NO");
            }
            bw.newLine();
        }
        bw.flush();
        bw.close();
        br.close();
    }

}