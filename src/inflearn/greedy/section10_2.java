package inflearn.greedy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

//회의실 배정
public class section10_2 {
    public static class Time implements Comparable<Time>{
        int start;
        int end;

        public Time(int start, int end) {
            this.start = start;
            this.end = end;
        }

        public int compareTo(Time time) {
            if (this.end == time.end) {
                return this.start - time.start;
            }
            return this.end - time.end;
        }
    }
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        Time[] meeting = new Time[N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            meeting[i] = new Time(Integer.parseInt(st.nextToken()),
                    Integer.parseInt(st.nextToken()));
        }
        Arrays.sort(meeting);
        int start = meeting[0].end;
        int count = 1;
        for (int i = 1; i < N; i++) {
            if (meeting[i].start >= start) {
                count++;
                start = meeting[i].end;
            }else{
                continue;
            }
        }
        System.out.println(count);
    }
}
