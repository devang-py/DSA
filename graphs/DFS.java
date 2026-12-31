import java.util.ArrayList;

public class DFS {

    static class Edge{
        int src;
        int des;
        int wt;
        public Edge(int s , int d, int w ){
            this.src=s;
            this.des=d;
            this.wt=w;
        }
    }


    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean[] vis){
        vis[curr]=true;
        System.out.print(curr+" ");
        for(int i=0 ; i<graph[curr].size() ;i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.des]){
                dfs(graph, e.des, vis);
            }
        }
    }

    public static Boolean HasPath(ArrayList<Edge>[] graph ,boolean[] vis, int src , int des ){
        if(src == des){
            return true;
        }

        vis[src]=true;
        for(int i=0 ; i<graph[src].size() ;i++){
            Edge e = graph[src].get(i);
           
            if(!vis[e.des] && HasPath(graph, vis, e.des, des)){
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        
        int V=7;
        //int arr[] = new int[] same syntax used below here

        ArrayList<Edge>[] graph = new ArrayList[V];

        for(int i=0 ; i<graph.length ;i++){
            graph[i] = new ArrayList<>();
        }

        //0- vertex 
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        //1-vertex 
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));
        
        //2 vertex
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        //3 vertex 
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4,1));
        graph[3].add(new Edge(3, 5,1));

        // 4 vertex 
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));
        
        //5 vertes 
        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        //6 vertex 
        graph[6].add(new Edge(6, 5, 1));

        boolean vis[] = new boolean[7];
        // dfs(graph, 0 , vis); //FIXME:  boy you were using same vis array twice in diff function thats why u werent getting answer

        System.out.println(HasPath(graph, vis, 0, 1));
    }
}
