package inflearn.greedy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.StringTokenizer;

//결혼식
public class section10_3 {
    public static class F implements Comparable<F>{
        int time;
        String event;

        public F(int time, String event) {
            this.time = time;
            this.event = event;
        }

        @Override
        public int compareTo(F o) {
            if (this.time == o.time) {
                return o.event.compareTo(this.event);
            }
            return this.time - o.time;
        }
    }
    static void main(String[] args) throws IOException {
        int max = 0;

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        ArrayList<F> list = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            list.add(new F(Integer.parseInt(st.nextToken()),
                    "IN"));
            list.add(new F(Integer.parseInt(st.nextToken()),
                    "OUT"));
        }

        Collections.sort(list);
        int now = 0;
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i).event, "IN")) {
                now++;
            } else {
                now--;
            }
            max = Math.max(max, now);
        }
        System.out.println(max);

    }
}
