package inflearn.advanced_graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

//피자 배달 거리
public class section9_14 {
    public static ArrayList<int[]> z;
    public static ArrayList<int[]> p;
    public static int[][] min_pizza;
    public static int[][] map;
    public static int M;
    static int[] comb; //피자집선택배열
    static int answer = Integer.MAX_VALUE;

    static void DFS(int L, int S) {
        if (L == M) {
            //선택된 피자집 중 최소 거리

            int sum = 0;
            for (int i = 0; i < z.size(); i++) {
                int min = Integer.MAX_VALUE;
                for (int j = 0; j < comb.length; j++) {
                    //현재집과피자집까지의거리
                    int s = comb[j];
                    min = Math.min(min,min_pizza[i][s]);
                }
                sum += min;
            }
            answer = Math.min(sum, answer);
            return;
        } else {
            for (int i = S; i < p.size(); i++) {
                //피자집 M개 선택
                comb[L] = i;
                DFS(L+1,i+1);
            }
        }
    }

    static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
    );
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N =Integer.parseInt(st.nextToken());
        M =Integer.parseInt(st.nextToken());
        map = new int[N+1][N+1];
        z = new ArrayList<>();
        p = new ArrayList<>();
        comb = new int[M];

        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 1) z.add(new int[]{i,j});
                else if(map[i][j] == 2) p.add(new int[]{i,j});
            }
        }

        min_pizza = new int[z.size()][p.size()];
        for (int i = 0; i < z.size(); i++) {
            for (int j = 0; j < p.size(); j++) {
                //z = (1,2) (2,1) (2,4) (3,3) (4,3)
                int zx = z.get(i)[0];
                int zy = z.get(i)[1];

                int px = p.get(j)[0];
                int py = p.get(j)[1];

                int min = Math.abs(zx-px) + Math.abs(zy-py);
                min_pizza[i][j] = min;
            }
        }

        DFS(0, 0);
        System.out.println(answer);

    }
}
