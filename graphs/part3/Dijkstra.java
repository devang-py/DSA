package part3;

import java.util.*;
import java.util.ArrayList;
import java.util.PriorityQueue;

public class Dijkstra{
    static class Edge{
        int src;
        int des;
        int wt;

        public Edge(int s, int d, int w){
            this.src=s;
            this.des=d;
            this.wt=w;
        }
    }

    static class Pair implements Comparable<Pair>{
        int n;
        int path;

        public Pair(int n, int p){
            this.n=n;
            this.path=p;
        }

        @Override
        public int compareTo(Pair p1){
            return this.path-p1.path; // path basedd sorting for my pairs in ascending 0,1,2,3...
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0 ;i<graph.length ;i++){
            graph[i] = new ArrayList<>();
        }

        //0 vertices 
        graph[0].add(new Edge(0,1,2));
        graph[0].add(new Edge(0,2,4));

        //1 vertices
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,7));

        //2 vertices
        graph[2].add(new Edge(2,4,3));

        //3 vertex
        graph[3].add(new Edge(3,5,1));

        //4 vertex
        graph[4].add(new Edge(4,3,2));
        graph[4].add(new Edge(4,5,5));


    }

    public static void dikjstra(ArrayList<Edge>[] graph , int src){
        int dist[] = new int[graph.length]; // dit of source to i 
        for(int i=0 ;i<graph.length ;i++){
            if(i != src){
                dist[i] = Integer.MAX_VALUE; // make infinity except source
            }
        }
        dist[src] = 0; // source to source distance is 0
        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(src,0));

        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.n]){
                vis[curr.n]=true;
                //neighbours
                for(int i=0 ;i<graph[curr.n].size() ;i++){
                    Edge e= graph[curr.n].get(i);
                    int u= e.src;
                    int v= e.des;
                    int wt = e.wt;

                    if(dist[u] + wt <dist[v]){//updation condtion reached 
                        dist[v] = dist[u] + wt;
                        pq.add( new Pair(v, dist[v]));
                    }
                }
            }
        }

        //print all  source to vertices shortest distances
        for(int i=0 ;i<dist.length ;i++){
            System.out.print(dist[i] + " ");
        }
    }
    
    public static void main(String[] args) {
        int V=6;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        int src=0 ;
        
        dikjstra(graph, src);
    } 
}