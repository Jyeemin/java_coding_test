package inflearn.dynamic_programming;

import java.util.Scanner;

public class section11_3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        int[] dp = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            dp[i] = 1;
        }


        for (int i = 1; i < N; i++) {
            int max = 0;
            for (int j = 0; j < i; j++) {
                if (arr[i] > arr[j]) {
                    max = Math.max(max,dp[j]);
                }
            }
            dp[i] = max+1;
        }



        int max = 0;
        for (int i = 0; i < N; i++) {
            max = Math.max(max,dp[i]);
        }
        System.out.println(max);
    }
}
