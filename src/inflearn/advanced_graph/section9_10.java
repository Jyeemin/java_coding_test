package inflearn.advanced_graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class section9_10 {
    static int[][] miro;
    static int[] dx={-1,0,1,0};
    static int[] dy={0,1,0,-1};
    static int cnt = 0;
    static int[][] visited;

    static public void DFS(int x,int y){
        //1은 벽이고 0은 통로

        if (x == 7 && y == 7) {
            cnt++;
            return;
        } else {
            for (int i = 0; i < dx.length; i++) {
                    int nx = x +dx[i];
                    int ny = y +dy[i];
                    if (nx >= 1 && nx <= 7 && ny >= 1 && ny <= 7 ) {
                        if (miro[nx][ny] == 0 && visited[nx][ny] == 0) {
                            visited[nx][ny] = 1;
                            DFS(nx,ny);
                            visited[nx][ny] = 0;
                        }
                    }


            }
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
        DFS(1,1);
        System.out.println(cnt);
    }
}
