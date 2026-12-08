package inflearn.dynamic_programming;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class section11_4 {
    public static class Brick implements Comparable<Brick> {
        int extent;
        int height;
        int weight;

        public Brick(int extent, int height, int weight) {
            this.extent = extent;
            this.height = height;
            this.weight = weight;
        }

        @Override
        public int compareTo(Brick o) {
            return o.extent - this.extent;
        }
    }
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        Brick[] arr = new Brick[N];
        int[] dp = new int[N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            arr[i] = new Brick(Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken()));
        }
        Arrays.sort(arr);

// 정렬한 다음 dp 초기화
        for (int i = 0; i < N; i++) {
            dp[i] = arr[i].height;
        }
        //밑면 내림차순 정렬
        //dp[i] i번째벽돌을 가장 아래에 높았을때만들수있는 최대 탑 높이

        for (int i = 1; i < N; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j].extent > arr[i].extent &&
                        arr[j].weight > arr[i].weight) {
                    dp[i] = Math.max(dp[i], dp[j]+arr[i].height);
                }
            }
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < N; i++) {
            max = Math.max(max, dp[i]);
        }

        System.out.println(max);
    }
}
