

public class disjoinntSet {
    static int n=7;
    static int[] par= new int[n];
    static int[] rank= new int[n];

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

    void main(){
        init();
        union(1,3);
        System.out.println(find(3));
        union(2,4);
        union(3,6);
        union(1, 4);
        System.out.println(find(3));
        System.out.println(find(4));
        union(1, 5);
    }
}
