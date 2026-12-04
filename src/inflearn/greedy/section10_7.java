package inflearn.greedy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

//원더랜드
public class section10_7 {
    static int parent[];
    static ArrayList<Node> road;
    static int cost = 0;

    public static class Node implements Comparable<Node>{
        int start;
        int end;
        int value;

        public Node(int start,int end, int value) {
            this.start = start;
            this.end = end;
            this.value = value;
        }

        @Override
        public int compareTo(Node node) {
            return this.value - node.value;
        }
    }
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringTokenizer st = new StringTokenizer(
                br.readLine()
        );

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        parent = new int[N+1];
        road = new ArrayList<>();
        for (int i = 0; i < N + 1; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            int value = Integer.parseInt(st.nextToken());

            road.add(new Node(v1,v2,value));
        }

        //원더랜드 시작
        Collections.sort(road);
        for (int i = 0; i < road.size(); i++) {
            Node node = road.get(i);
            if (find(node.start) != find(node.end)) {
                union(node.start, node.end);
                cost += node.value;
            } else {
                continue;
            }
        }

        System.out.println(cost);

    }

    public static int find(int x) {
        if (x == parent[x]) {
            return x;
        } else {
            return parent[x] = find(parent[x]);
        }
    }

    public static void union(int x, int y) {
        x = find(x);
        y = find(y);

        if (x != y) {
            if (x < y) {
                parent[y] = x;
            } else {
                parent[x] = y;
            }
        }
    }
}
