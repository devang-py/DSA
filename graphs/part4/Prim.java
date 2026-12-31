import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

public class Prim {
    //classes----------------------------------------------------------------------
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
        int src;
        int ver;
        int cost;

        public Pair(int s, int v, int c){
            this.src=s;
            this.ver=v;
            this.cost=c;
        }

        @Override
        public int compareTo(Pair p2){
            return this.cost - p2.cost;
        }
    }

    //functions --------------------
    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        // 0 -> 1,2,3
        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));
        //1 -> 0,3
        graph[1].add(new Edge(1, 0, 10));
        graph[1].add(new Edge(1, 3, 40));
        //2 -> 0,3
        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 50));
        //3 -> 1,2
        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2, 50));

        //graph looks
        /*
          0
        / | \
     10/  |30\15
      /   |   \
     1----|----2
     \ 40 | 50/
      \   |  /
          3
        
        Edges:
        0 -> 1 (10)
        0 -> 2 (15)
        0 -> 3 (30)
        1 -> 3 (40)
        2 -> 3 (50)
        */
    }

    public static void prim(ArrayList<Edge>[] graph){

        //required sturctures---
        ArrayList<Edge> mst =new ArrayList<>();
        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq= new PriorityQueue<>();
        //---
        pq.add(new Pair(0,0,0));
        int finalCost=0; // final(min) cost of mst


        while(!pq.isEmpty()){
            Pair curr= pq.remove();
            if(!vis[curr.ver]){
                vis[curr.ver]=true;
                finalCost += curr.cost;
                mst.add(new Edge(curr.src, curr.ver, curr.cost));

                for(int i=0 ;i<graph[curr.ver].size() ; i++){
                    Edge e= graph[curr.ver].get(i);
                    pq.add(new Pair(e.src, e.des , e.wt));
                }
            }
        }

        System.out.println("final (min) cost of the mst is :" + finalCost);
        //printing mst 
        for(Edge e : mst){
            System.out.print("["+e.src+","+e.des+","+e.wt +" ]");
        }
    }
    public static void main(String[] args) {
        int V=4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        prim(graph);
    }
}
