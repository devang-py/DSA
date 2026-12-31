import java.util.*;
public class topologicalSort {
    static class Edge{
        int src;
        int dest;

        public Edge(int s,int d){
            this.src=s;   
            this.dest=d;
        }
    }

    public static void toposort(ArrayList<Edge>[] graph , boolean[] vis){
        Stack<Integer> stack = new Stack<>();
        for(int i=0 ;i <graph.length ; i++){
            if(!vis[i]){
                topoutil(graph , vis, i, stack);
            }
        }

        while(!stack.isEmpty()){
            System.out.print(stack.pop() + " ");
        }
    }

    public static void topoutil(ArrayList<Edge>[] graph ,boolean[] vis , int curr, Stack<Integer> stack) {
        vis[curr] =true;
        for(int i=0 ;i<graph[curr].size() ;i++){
            Edge e= graph[curr].get(i);
            if(!vis[e.dest]){
                topoutil(graph , vis, e.dest,stack);
                
            }
        }
        stack.push(curr);
        

    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        int V=6;
        boolean vis[] = new boolean[V];

       
         ArrayList<Edge>[] graph = new ArrayList[V];

        for(int i=0 ;i<graph.length ;i++){
            graph[i] = new ArrayList<>();
        }

        //0
        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,1));

        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));

        graph[5].add(new Edge(5,0));
        graph[5].add(new Edge(5,2));
       
        toposort(graph , vis);
    }
}