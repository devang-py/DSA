
import java.util.*;

public class connectionCitiesWithGraph{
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
        int src;//src
        int v;//des
        int path;//wt

        public Pair(int v, int p, int s){
            this.src=s;
            this.v=v;
            this.path=p;
        }

        @Override 
        public int compareTo(Pair p2){
            return this.path-p2.path;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph, int[][] cities, int V){
        //intializing the grpah firs t
        for(int i=0 ;i<V ;i++) graph[i] = new ArrayList<>();

        //making graph as per given arrays instruction 
        for(int i=0; i<cities.length ;i++){
            for(int j=1 ;j<cities[0].length; j++){
                if( cities[i][j]!=0 ){
                    graph[i].add(new Edge(i,j,cities[i][j]));
                }
            }
        }
    }

    public static void connectCities(ArrayList<Edge>[] graph, int V){

        PriorityQueue<Pair> pq =new PriorityQueue<>();
        boolean[] vis = new boolean[V];
        ArrayList<Pair> res = new ArrayList<>();
        int pathValue=0;

        pq.add(new Pair(0, 0,0));

        while(!pq.isEmpty()){
            Pair curr= pq.remove();
            
            if(!vis[curr.v]){
                vis[curr.v]=true;
                pathValue+=curr.path;
                res.add(new Pair(curr.src, curr.v, curr.path));

                for(int i=0; i<graph[curr.v].size() ;i++){
                    Edge e= graph[curr.v].get(i);
                    pq.add(new Pair(e.des, e.wt, e.src));
                }
            }
        }
        pq.clear();
        System.out.println("final min value of the shortest connection to all citites is:" + pathValue);
        System.out.println(res);
    }
    public static void main(String[] args) {
        int V=5; // nodes are 0,1,2,3,4 total 5
        int cities[][] = {
            {0,1,2,3,4},
            {1,0,5,0,7},
            {2,5,0,6,0},
            {3,0,6,0,0},
            {4,7,0,0,0}
        };

        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph, cities, V);

        connectCities(graph,V);
    }
}
