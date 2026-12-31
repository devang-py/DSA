import java.util.*;

public class krushkal {

    static int n=7;
    static int[] par= new int[n];
    static int[] rank= new int[n];

    class Edge implements Comparable<Edge>{
        int src;
        int des;
        int wt;

        public Edge(int s,int d,int w){
            this.src=s;
            this.des=d;
            this.wt=w;
        }

        @Override 
        public int compareTo(Edge e2){
            return this.wt-e2.wt;
        }
    }

    void init(){
        //intializing ranks - as 0
        for (int val : rank){
            val=0;
        }
        //intializing there parents as themself 
        for(int i=0; i<par.length ;i++){
            par[i]=i;
        }
    }

    int find(int x){
        if(x == par[x]){
            return x;
        }

        return par[x] = find(par[x]); //path compression 
        //without path compression it can be written as 
        // return find(par[x]);
    }

    void union(int a, int b){
        int parA= find(a);
        int parB= find(b);

        if(rank[parA] == rank[parB]){
            // b -> a b joins a so 
            //parb will become para and rank of ++
            par[parB]= parA;
            rank[parA]++;
        }else if( rank[parA] < rank[parB]){
            par[parA]= parB;
        }else{
            par[parB]= parA;
        }
    }

    void createGraph(ArrayList<Edge> graph){
        graph.add(new Edge(0,1,10));
        graph.add(new Edge(0,2,15));
        graph.add(new Edge(0,3,30));
        graph.add(new Edge(1,3,40));
        graph.add(new Edge(2,3,50));
    }

    void  krushkal(ArrayList<Edge> graph, int V){
        init();
        Collections.sort(graph);
        int mstCount=0;
        int Count=0;

        for(int i=0; Count<V-1 ; i++){
            Edge e= graph.get(i);

            int parA= find(e.src);
            int parB= find(e.des);

            if( parA != parB){
                union(e.src, e.des);
                mstCount+= e.wt;
                Count++;
            }
        }

        IO.print("the toatal of the mst found by krushkal is :" + mstCount);
    }

    void main(){
        int V=4;
        ArrayList<Edge> graph = new ArrayList<>();
        createGraph(graph);
        krushkal(graph, V);
    }

}
