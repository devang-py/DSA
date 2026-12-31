package hw1;

import java.util.*;

public class cycleBfs {

    public static void addEdge(ArrayList<Integer> adj[] , int u ,int v){
        adj[u].add(v);
        adj[v].add(u);
    }

    public static boolean isCycleDisconnected(ArrayList<Integer> adj[] , boolean vis[] ,int src , int V){
        int par[] = new int[V];
        Arrays.fill(par,-1); // intitalizing parent array

        Queue<Integer> q= new LinkedList<>();
        vis[src]=true;
        q.add(src);

        while(!q.isEmpty()){
            int u =q.poll();

            for(int i=0 ; i<adj[u].size() ; i++){
                int v= adj[u].get(i);
                if(!vis[v]){
                    vis[v]=true;
                    par[v]=u;
                    q.add(v);
                }else if(par[u] !=v){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycleConnected(ArrayList<Integer> adj[] , int V ){
        // visited boolean array will be created in this main fucntion 
        // and then passedd to util function 
        boolean vis[] = new boolean[V];
        Arrays.fill(vis, false);

        for(int i=0 ;i<V ;i++ ){
            if(!vis[i]){
                if(isCycleDisconnected( adj , vis , i ,  V)) 
                    return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int V=4;
        ArrayList<Integer> adj[] = new ArrayList[V];

        //declaring AL at each i 
        for(int i=0 ;i<V ;i++)
            adj[i] = new ArrayList<>();

        //THE CYCLE USED
        //0-1 , 1-2 , 2-0 , 2-3
        //  0
    //     / \
    //    1---2---3

        addEdge(adj, 0, 1);
        //addEdge(adj, 1, 2);
        addEdge(adj, 2, 0);
        addEdge(adj, 2, 3);

        System.out.println(isCycleConnected(adj, V));
    }
}
