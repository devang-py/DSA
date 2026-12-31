import java.util.*;



public class cheapestFlightWithKStops{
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

    static class Info{ // Info class
        int v;
        int stops;
        int cost;

        public Info(int v, int c, int s){
            this.v=v;
            this.cost=c;
            this.stops=s;
        }
    }

    public static void createGraph(int[][] flight, ArrayList<Edge>[] graph ){
        //declared
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        //putting values accordding to formate 
        for(int i=0 ;i<flight.length; i++){
            
            int src=flight[i][0];
            int des=flight[i][1];
            int wt=flight[i][2];
            Edge e= new Edge(src,des,wt);

            graph[src].add(e);
        }
    }

    public static int cheapFlight(int[][] flight, int n , int src, int dest ,int k){
        ArrayList<Edge>[] graph = new ArrayList[n];
        createGraph(flight, graph);

        int[] dist= new int[n];
        for(int i=0; i<dist.length ;i++){
            if(i!=src) dist[i]= Integer.MAX_VALUE;
        }

        Queue<Info> q= new LinkedList<>();
        q.add(new Info(src,0,0));

        while(!q.isEmpty()){
            Info curr= q.remove();

            if(curr.stops>k){
                break;
            }

            for(int i=0; i<graph[curr.v].size() ;i++){
                Edge e=graph[curr.v].get(i);
                int u= e.src;
                int v= e.des;
                int wt= e.wt;
                // FIXME: 3 CONDIITONS TO CHECK 
                if(dist[u] != Integer.MAX_VALUE && curr.cost +wt < dist[v] && curr.stops<=k){ //here we can write dist[u] instead of curr.cost but the 
                    //                                                                          dist[u] mightve changed if in any iteration its value gets low so that wont be wt of the path that we want so we just check the cost of curr
                    dist[v] = curr.cost +wt;
                    q.add(new Info(v , curr.cost+wt ,curr.stops+1));

                }
            }
        }

        if(dist[dest] == Integer.MAX_VALUE){
            return -1;
        }else{
            return dist[dest];
        }
    }
    public static void main(String[] args) {
        int n=4;
        //formate-- {src, dest ,price or cost whatever}
        int flight[][] ={{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
        // stops k==1 , destination in grpag is node 3 and source it 0 and totalt numbe of the node are 4
        System.out.println("the cheapest you can have is : " + cheapFlight(flight, n, 0, 3, 1));

    }
}