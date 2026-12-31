package classProblem;
import java.util.*;

public class StrongRow {
    static class Row{
        int sol=0;
        int idx;

        Row(int[] arr ,int idx){
            for(int i=0 ; i<arr.length ;i++){
                if(arr[i] == 1){
                    this.sol++;
                }
            }
            this.idx = idx;
        }
    }

    public static void main(String[] args) {
        PriorityQueue<Row> pq = new PriorityQueue<>((r1, r2) -> r1.sol==r2.sol ? r1.idx-r2.idx : Integer.compare(r2.sol, r1.sol));

        int[][] ques ={
            {1,0,0,0},
            {1,1,1,1},
            {1,0,0,0},
            {1,0,0,0}
        };

        for(int i=0 ; i<ques.length ; i++){
            pq.add(new Row(ques[i], i));
        }
        pq.remove();
        System.out.println(pq.peek().idx);
    }
}
