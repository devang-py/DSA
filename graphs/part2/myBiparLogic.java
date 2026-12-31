

import java.util.*;

public class myBiparLogic {
    static class Edge{
        int src;
        int dest;

        public Edge(int s , int d){
            this.src=s;
            this.dest=d;
        }
    }

    public static boolean bfs(ArrayList<Edge>[] graph , boolean[] vis , int[] col){
        for(int i=0 ;i <graph.length ;i++){
            if(col[i] ==-1){
                if(bfsUtil(graph, vis, col , i))
                    return true;
            }
        }
        return false;
    }

    public static boolean bfsUtil(ArrayList<Edge>[] graph, boolean[] vis, int[] col, int curr){
        Queue<Integer> q= new LinkedList<>();
        col[curr]=0;
        q.add(curr);

        while(!q.isEmpty()){
            int Newcurr = q.remove();
            for(int i=0 ; i<graph[Newcurr].size() ;i++){
                Edge e= graph[Newcurr].get(i);
                if(col[e.dest] == -1){
                    int newcol = col[Newcurr] ==0 ? 1 :0;
                    col[e.dest] = newcol;
                    q.add(e.dest);
                }else if(col[e.dest] == col[Newcurr]){
                    return false;
                }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        int[] col = {-1,-1,-1,-1};
        boolean[] vis = new boolean[4];

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = (ArrayList<Edge>[]) new ArrayList[4];

        for(int i=0 ; i<graph.length ;i++){
            graph[i] = new ArrayList<>();
        }

        //0- vertex 
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        //1-vertex 
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));
        
        //2 vertex
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 3));

        //3 vertex 
        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 2));

        // //4 vertex 
        // graph[4].add(new Edge(4,2));
        // graph[4].add(new Edge(4,3));


        System.out.println(bfs(graph, vis, col));
    }
}
