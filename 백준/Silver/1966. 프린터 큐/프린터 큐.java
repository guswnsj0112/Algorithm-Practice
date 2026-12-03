
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            Deque<int[]> queue = new ArrayDeque<>();

            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            StringTokenizer importance = new StringTokenizer(br.readLine());

            // 1. 문서의 인덱스와 중요도를 큐에 저장
            for (int j = 0; j < N; j++) {
                int importanceAssign = Integer.parseInt(importance.nextToken());
                queue.addLast(new int[]{j, importanceAssign});
            }

            int printCount = 0;

            // 2. 큐가 빌 때까지 문서 처리
            while (!queue.isEmpty()) {
                int[] current = queue.pollFirst();

                boolean hasHigher = false;

                // 3. 더 중요한 문서가 있는지 확인
                for (int[] document : queue) {
                    if (document[1] > current[1]) {
                        hasHigher = true;
                        break;
                    }
                }

                if (hasHigher) {
                    // 더 중요한 문서가 있으면 맨 뒤로 이동
                    queue.addLast(current);
                } else {
                    // 현재 문서를 인쇄
                    printCount++;

                    // 4. 찾는 문서라면 출력하고 종료
                    if (current[0] == M) {
                        bw.write(String.valueOf(printCount));
                        bw.newLine();
                        break;
                    }
                }
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }
}
