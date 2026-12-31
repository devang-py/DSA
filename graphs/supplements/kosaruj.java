package supplements;
import java.util.*;
public class kosaruj {

    //class of edge
    class Edge{
        int src;
        int des;

         public Edge(int s, int d){
            this.src=s;
            this.des=d;
         }
    }

    //graph initialization function 
    void creategraph(ArrayList<Edge> graph[], int V){
        for(int i=0 ;i <V ;i++){
            graph[i] = new ArrayList<>();
        }

        // making the graph - directed
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 4));

        //visuals oof graph
 /*
    Directed Graph
          2 ---> 1
          ^     /   
          |    /  
          |   /    
          0<--
          |
          |
          v
          3 ---> 4
*/
    }

    void topsort(ArrayList<Edge> graph[], int curr, boolean vis[], Stack<Integer> s){
        vis[curr]=true;
        for(int i=0; i< graph[curr].size();i++){
            Edge e= graph[curr].get(i);
            if(!vis[e.des]){
                topsort(graph,e.des, vis, s);
            }
        }

        //push in stack while backtracking
        s.push(curr);
    }

    void dfs(ArrayList<Edge> trans[] , int curr, boolean[] vis){
        vis[curr]=true;
        System.out.print(curr+ " ");

        for(int i=0; i< trans[curr].size();i++){
            Edge e= trans[curr].get(i);
            if(!vis[e.des]){
                dfs(trans,e.des, vis);
            }
        }
    }

    void kosaraju(ArrayList<Edge> graph[], int V){
        //step- 1 (topological sort and store in stack)
        Stack<Integer> s = new Stack<>();
        boolean vis[] = new boolean[V];
        for(int i=0 ;i<V; i++){
            if(! vis[i]){
                topsort(graph, i, vis, s);
            }
    }

        //step-2 (transpose of the graph)
        ArrayList<Edge> transpose[]= new ArrayList[V];
        for(int i=0 ;i<transpose.length ;i++){
            vis[i]= false; // reinit
            transpose[i]= new ArrayList<>();
        }
            //made transpose graph -Algo
        for(int i=0; i<V ;i++){
            for(int j=0 ; j<graph[i].size() ;j++){
                Edge e = graph[i].get(j);//need to change src -> des to des -> src
                transpose[e.des].add(new Edge(e.des, e.src));
            }
        }

        //step-3 (now get val from stack and dfs for it)

        while(!s.isEmpty()){
            int curr= s.pop();
            
            if(!vis[curr]){
                IO.println("SCC -> ");
                dfs(transpose,curr, vis);
                IO.println();
            }
        }

    }

    void main(){
        int V=5;
        ArrayList<Edge> graph[] = new ArrayList[V];

        creategraph(graph, V);
        kosaraju(graph, V);
    }
}
