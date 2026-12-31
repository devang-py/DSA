
import java.util.*;

public class CycleDetection {
    static class Edge{
        int src;
        int dest;

        public Edge(int s,int d){
            this.src=s;   
            this.dest=d;
        }
    }

    public static boolean dfsDetectCycle(ArrayList<Edge>[] graph , boolean[] vis){
        for(int i=0 ;i<graph.length ;i++){
            if(!vis[i]){
                if(dfsUtilhasCycle(graph, vis, i, -1)) return true ;
                //cycles exist in one of the parts of graph 
            }
        }

        return false;
    }  

    public static boolean dfsUtilhasCycle(ArrayList<Edge>[] graph, boolean[] vis, int curr, int parent ){
        vis[curr]=true;

        for(int i=0 ; i< graph[curr].size() ;i++){
            Edge e= graph[curr].get(i);
            //case -3
            if(!vis[e.dest] && dfsUtilhasCycle(graph, vis, e.dest, curr) ){
                return true;
            }//case -1
            else if(vis[e.dest] && e.dest != parent){
                return true ;
            }
            //case-2 -> continue (it will do that automatically dawg) so? do nothing...
        }
        return false;
    }

    public static void main(String[] args) {
        int V=5;
        boolean vis[] = new boolean[V];

        ArrayList<Edge>[] graph = new ArrayList[V];

        for(int i=0 ;i<graph.length ;i++){
            graph[i] = new ArrayList<>();
        }

        //0- vertex 
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        //1 vertex 
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        //2 vertex
        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2,0));

        //3 vertex
        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        //4 vertex 
        graph[4].add(new Edge(4,3));

        dfsDetectCycle(graph, vis);

    }
}
