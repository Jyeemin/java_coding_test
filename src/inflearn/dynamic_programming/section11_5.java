package inflearn.dynamic_programming;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.StringTokenizer;

public class section11_5 {
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
               new InputStreamReader(System.in)
        );
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int[] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        int M = Integer.parseInt(st.nextToken());

        //거스름돈 n원을 만들때 필요한 최소 동전 개수
        int[] dy = new int[M+1];
        Arrays.fill(dy,1000);
        dy[0] = 0;
        //M원을 만드는 동전의 최소 개수
        for (int coin : arr) {
            for (int i = coin; i < M+1; i++) {
                dy[i] = Math.min(dy[i], dy[i-coin]+ 1);
            }

        }
        System.out.println(dy[M]);






}
    }
