package book;

import java.util.Scanner;

//백준1541
public class greedy39 {
    static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        String str = sc.nextLine();
        String[] split = str.split("-");

        int answer = 0;
        for (int i = 0; i < split.length; i++) {
            String s = split[i];
            String[] plus = s.split("\\+");
            int tmp = 0;
            for (int j = 0; j < plus.length; j++) {
                tmp += Integer.parseInt(plus[j]);
            }
            if (i == 0) {
                answer += tmp;
            } else {
                answer -= tmp;
            }

        }

        System.out.println(answer);
    }
}
