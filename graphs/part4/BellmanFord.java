//i used an arraylist of edges to make the code look more optimal or easier to read

import java.util.*;

public class BellmanFord{
    static class Edge{
        int src;
        int des;
        int wt;

        public Edge(int s,int d, int wt){
            this.src=s;
            this.des=d;
            this.wt=wt;
        }
    }

    public static void createGraph(ArrayList<Edge> graph) {
        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));
        graph.add(new Edge(1, 2, -4));
        graph.add(new Edge(2, 3, 2));
        graph.add(new Edge(3, 4, 4));
        graph.add(new Edge(4, 1, -1));
}

    public static void bellmanFord(ArrayList<Edge> graph , int V , int src){
        int dist[] = new int[V];
        dist[src]=0;
        //intializind dist
        for(int i=0 ;i<V ;i++){
            if(i!=src){
                dist[i] = Integer.MAX_VALUE;
            }
        }

        for(int i=0 ;i<V-1 ;i++){ // tc: O(V*E)
            for(int j=0 ;j<graph.size() ;j++){
                Edge e= graph.get(j);
                //for better understanding doint this dont use it everywhere
                int u=e.src;
                int v=e.des;
                int wt= e.wt;
                if(dist[u] != Integer.MAX_VALUE && dist[u] +wt <dist[v]){
                    dist[v] = dist[u] +wt;
                }
            }
        }

        System.out.println("the distances from 0 are : ");
        for(int i=0 ;i< V ;i++){
            System.out.print(dist[i] +" ");
        }
    }


    public static void main(String[] args) {
        ArrayList<Edge> graph = new ArrayList<>();
        createGraph(graph);
        int V=5;
        bellmanFord(graph, V, 0);
        
    }
}