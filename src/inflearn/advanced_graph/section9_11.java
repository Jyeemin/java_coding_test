package inflearn.advanced_graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class section9_11 {
    static int[][] miro;
    static int[][] visited;
    static Queue<int[]> q;
    static int cnt = Integer.MAX_VALUE;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};

    public static void BFS() {
        int L = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int k = 0; k < size; k++) {
                int[] now = q.poll();
                int x = now[0];
                int y = now[1];
                if (x == 7 && y == 7) {
                    cnt = L;
                }

                for (int i = 0; i < dx.length; i++) {
                    int nx = x + dx[i];
                    int ny = y + dy[i];
                    if (nx >= 1 && nx <= 7 && ny >= 1 && ny <= 7) {
                        if (visited[nx][ny] == 0 && miro[nx][ny] == 0) {
                            visited[nx][ny] = 1;
                            q.offer(new int[]{nx,ny});
                        }
                    }
                }
            }
            L++;
        }

    }

    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st;
        miro = new int[8][8];
        visited = new int[8][8];

        for (int i = 1; i <= 7; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= 7; j++) {
                miro[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        visited[1][1] = 1;
        q = new LinkedList<>();
        q.offer(new int[]{1,1});
        BFS();

        if (cnt == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(cnt);
        }
    }
}
