import java.util.*;

public class kahnAlgo{

    public static class Edge {
        int s, d;
        Edge(int s, int d) {
            this.s = s;
            this.d = d;
        }
    }

    @SuppressWarnings("unchecked")
    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    public static void calcIndeg(ArrayList<Edge> graph[], int indeg[]) {
       for(int i=0 ; i<graph.length ;i++){
        int v=i;
        for (Edge e : graph[v]) {
            indeg[e.d]++;
        }
       }
    }

    public static void topSort(ArrayList<Edge>[] graph ,int[] indeg){
        Queue<Integer> q = new LinkedList<>();
        calcIndeg(graph , indeg);
        for(int i=0 ;i<indeg.length ;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int curr =q.remove();
            System.out.print(curr+ " ");
            for(int i=0 ; i< graph[curr].size() ;i++){
                Edge e= graph[curr].get(i);
                indeg[e.d]--;
                if(indeg[e.d]==0)
                    q.add(e.d);
            }
        }
        System.out.println("");
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];
         int indeg[] = new int[graph.length];
        createGraph(graph);
        topSort(graph, indeg);

    }
}