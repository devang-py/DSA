
import java.util.*;
public class Bipartite {
    
    static class Edge{
        int src;
        int des;
        int col;

        public Edge(int s , int d){
            this.src=s;
            this.des=d;
            this.col=-1;
        }
    }

    public static int colDecider(int col){
        if(col==0){
            return 1;
        }else if(col ==1){
            return 0;
        }

        return 0;
    }

    public static Boolean bfs(ArrayList<Edge>[] graph , boolean[] vis){//   O(V+E) v vertices e edges 
        int col[] = new int[graph.length];
        for(int i=0 ; i<col.length ; i++){
            col[i] =-1;
        }
        Queue<Integer> q = new LinkedList<>();

        for(int i=0 ; i<graph.length ; i++){ //FIXME:   mistakes here bunch of em you did
            
            if(col[i] ==-1){
                //bfs
                q.add(i);
                col[i]=0;//yellow

                while(!q.isEmpty()){ //FIXME:   mistakes here bunch of em you did
                    int curr = q.remove();
                    for(int j=0 ; j<graph[i].size() ; j++){ //FIXME:   mistakes here bunch of em you did
                        Edge e= graph[i].get(j);
                        if(col[e.des] ==-1){
                            int nextCol = col[curr] ==0 ? 1 :0 ;
                            col[e.des] = nextCol;
                            q.add(e.des);
                        }else if(col[e.des] == col[curr]){
                            return false;
                        }
                    }
                }
            }
        }


        return true;
    }

    public static void main(String[] args) {
        int V=4;
        //int arr[] = new int[] same syntax used below here

        ArrayList<Edge>[] graph = new ArrayList[V];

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
        

        boolean[] vis = new boolean[V];
        System.out.println(bfs(graph , vis));
    }
}
