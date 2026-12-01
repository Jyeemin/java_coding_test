package inflearn.advanced_graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class section9_12 {
    static int[][] tomato;
    static int M,N;
    static int day = 0;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};
    static Queue<int[]> q;
    static boolean flag = false;

    static public void BFS() {
        while (!q.isEmpty()) {
            int L = q.size();

            flag=false;
            for (int i = 0; i <N; i++) {
                for (int j = 0; j < M; j++) {
                    if (tomato[i][j] == 0) {
                        flag = true;
                    }
                }
            }

            if (!flag) {
                System.out.println(day);
                return;
            }


            for (int i = 0; i < L; i++) {
                int[] now = q.poll();
                for (int j = 0; j < 4; j++) {
                    int nx = now[0] + dx[j];
                    int ny = now[1] + dy[j];
                    if (nx >= 0 && nx <N && ny >= 0 && ny <M) {
                        if (tomato[nx][ny] == 0) {
                            tomato[nx][ny] = 1;
                            q.offer(new int[]{nx,ny});
                        }
                    }
                }
            }
            day++;
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (tomato[i][j] == 0) {
                    System.out.println(-1);
                    return;
                }
            }
        }

        System.out.println(day);
    }

    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringTokenizer st;
        st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        tomato = new int[N][M];
        q = new LinkedList<>();
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                tomato[i][j] = Integer.parseInt(st.nextToken());
                if (tomato[i][j] == 1) {
                    q.offer(new int[]{i, j});
                }
            }
        }
        BFS();


    }
}
