package inflearn.greedy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

//친구인가?
public class section10_6 {
    static int[] friend;

    public static int find(int x) {
        if (friend[x] == x) {
            return x;
        } else {
            return friend[x] = find(friend[x]);
        }
    }

    public static void union(int x, int y) {
        int dx = find(x);
        int dy = find(y);

        if (dx != dy) {
            //y를대표로
            if (dx < dy) {
                friend[dy] = dx;
            } else {
                friend[dx] = dy;
            }
        }
    }

    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        friend = new int[N+1];
        for (int i = 0; i < N+1; i++) {
            friend[i] = i;
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int f1 = Integer.parseInt(st.nextToken());
            int f2 = Integer.parseInt(st.nextToken());

            union(f1,f2);
        }

        st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        if (find(A) == find(B)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

    }

}
