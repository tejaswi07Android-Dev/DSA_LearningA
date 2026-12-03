package graphs;

import java.util.*;

public class GraphAlgorithms {

    public static class Edge{
        int src;
        int des;

        public Edge(int src, int des){
            this.src = src;
            this.des = des;
        }
    }

    public static class WeightedEdge {
        int src;
        int des;
        int weight;

        public WeightedEdge(int src, int des, int weight) {
            this.src = src;
            this.des = des;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        int V = 7;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createDirectedGraph(graph);
        System.out.println(kahnsAlgorithm(graph));

        int DV = 4;
        ArrayList<WeightedEdge>[] weightedGraph = new ArrayList[DV];

        createWeightedGraph(weightedGraph);
        System.out.println(Arrays.toString(dijkstra(weightedGraph, 0)));
    }

    /*
       1 ----- 3
     /         | \
   0           |  5 ---- 6
     \         | /
       2 ----- 4
    */

    public static void createDirectedGraph(ArrayList<Edge>[] graph) {
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 6));
    }

    public static void createWeightedGraph(ArrayList<WeightedEdge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new WeightedEdge(0, 1, 4));
        graph[0].add(new WeightedEdge(0, 2, 1));

        graph[1].add(new WeightedEdge(1, 3, 2));

        graph[2].add(new WeightedEdge(2, 3, 3));
    }

    public static int[] dijkstra(
            ArrayList<WeightedEdge>[] graph,
            int src
    ) {
        PriorityQueue<WeightedEdge> pq = new PriorityQueue<>(
                (a,b) -> Integer.compare(a.weight, b.weight)
        );

        int k = graph.length;
        int[] dist = new int[k];
        Arrays.fill(dist , Integer.MAX_VALUE);
        dist[src] = 0;

        pq.offer(new WeightedEdge(src, src, 0));



        while (!pq.isEmpty()){
            WeightedEdge curr = pq.poll();
            int u = curr.des;
            int currDist = curr.weight;

            if (currDist > dist[u]) {
                continue;
            }
            for(WeightedEdge edge : graph[u]){
                int v = edge.des;
                int newDist = currDist + edge.weight;
                if (newDist < dist[edge.des]){
                    dist[v] = newDist;

                    pq.offer(new WeightedEdge(u , v, newDist));
                }
            }


        }

        return dist;
    }

    public static ArrayList<Integer> topologicalSort(ArrayList<Edge>[] graph) {
        return new ArrayList<>();
    }

    public static ArrayList<Integer> kahnsAlgorithm(ArrayList<Edge>[] graph) {
        int[] indegree = new int[graph.length];

        for (ArrayList<Edge> edges : graph) {
            for (Edge edge : edges) {
                indegree[edge.des]++;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        Queue<Integer> que = new ArrayDeque<>();
        for(int i = 0; i < graph.length; i++){
            if(indegree[i] == 0){
                que.add(i);
            }
        }

        while(!que.isEmpty()){
            int curr = que.poll();
            ans.add(curr);

            for(Edge edge: graph[curr]){
                indegree[edge.des]--;

                if(indegree[edge.des] == 0)
                    que.add(edge.des);
            }
        }

        if(ans.size() < graph.length) {
            ArrayList<Integer> notValid = new ArrayList<>();
            notValid.add(-1);
            return notValid;
        }
        return ans;
    }
}
