import java.util.*;
 
public class directedCycle {
    static class Edge{
        int src;
        int des;
         
        public Edge(int s, int d){
            this.src=s;
            this.des=d;
        }
    }

    public static boolean isCycle(ArrayList<Edge>[] graph , boolean[] vis ,boolean[] st){
        for(int i=0 ;i<graph.length ;i++){
            if(!vis[i] ){
                if(iscycleutil(graph,vis,st,i)) return true;
            }
        }
       
        return false;
    }

    public static boolean iscycleutil(ArrayList<Edge>[] graph , boolean[] vis ,boolean[] st , int curr){
        vis[curr] =true;
        st[curr] =true;

        for(int i=0 ;i <graph[curr].size() ;i++){
            Edge e = graph[curr].get(i);
            if(!vis[curr] && iscycleutil(graph, vis, st, e.des)){
                return true;
            }else if(st[e.des]){
                return true;
            }
        }
        st[curr] =false;
        return false;
    }
    public static void main(String[] args){
        int V=4;

        ArrayList<Edge>[] graph = new ArrayList[V];

        for(int i=0 ; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        //0vertex
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        //1 vertex
        
        graph[1].add(new Edge(1, 3));
        //2 vertex
        graph[2].add(new Edge(2, 3));
        //3 vertex
        graph[3].add(new Edge(3, 0));

        boolean vis[] = new boolean[V];
        boolean st[] = new boolean[V];
        System.out.println(isCycle(graph , vis , st));
    }
}
