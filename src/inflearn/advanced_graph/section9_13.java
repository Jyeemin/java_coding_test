package inflearn.advanced_graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class section9_13 {
    static int N;
    static int[][] island;
    public static int cnt = 0;
    public static int[] dx={-1,0,1,0,-1,1,-1,1};
    public static int[] dy={0,1,0,-1,-1,1,1,-1};

    public static void DFS(int x, int y) {
        island[x][y] = 0;

            for (int i = 0; i < dx.length; i++) {
                int nx = x+dx[i];
                int ny = y+dy[i];
                if (nx >= 0 && nx < N && ny >= 0 && ny < N && island[nx][ny] == 1) {
                    DFS(nx,ny);

                }
            }


    }
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        island = new int[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                island[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (island[i][j] == 1) {
                    cnt++;
                    DFS(i,j);
                }

            }
        }


        System.out.println(cnt);
    }
}
