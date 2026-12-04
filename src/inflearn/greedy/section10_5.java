package inflearn.greedy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

//다익스트라알고리즘
public class section10_5 {
    public static class Node implements Comparable<Node>{
        int vex;
        int value;

        public Node(int vex, int value) {
            this.vex = vex;
            this.value = value;
        }

        @Override
        public int compareTo(Node node) {
            return this.value - node.value;
        }
    }
    //1번 정점에서 모든 정점으로의 최소 거리비용을 출력
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        System.in
                )
        );
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        //N정점수 M간선수

        int[] dist = new int[N+1];
        ArrayList<ArrayList<Node>> list
                = new ArrayList<>(N+1);
        //N+1개 만들고 1부터 쓰기
        for (int i = 0; i < N+1; i++) {
            list.add(new ArrayList<>());
            dist[i] = Integer.MAX_VALUE;
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            list.get(v1).add(new Node(v2,v));
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        dist[1] = 0;
        pq.offer(new Node(1,0));

        while (!pq.isEmpty()) {
            Node now = pq.poll();

            if (now.value > dist[now.vex]) {
                continue;
            }

            for (int i = 0; i < list.get(now.vex).size(); i++) {
                Node nextNode = list.get(now.vex).get(i);

                if (dist[nextNode.vex] > dist[now.vex] + nextNode.value) {
                    dist[nextNode.vex] = dist[now.vex]+nextNode.value;
                    pq.offer(new Node(nextNode.vex, dist[nextNode.vex]));
                }
            }
        }

        for (int i = 2; i < N+1; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println(i + " : impossible");
            } else {
                System.out.println(i+" : "+dist[i]);
            }
        }



    }
}
