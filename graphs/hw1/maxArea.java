package hw1;

import java.util.*;

public class maxArea {

    static class index{
        int r;
        int c;

        index(int r, int c){
            this.r=r;
            this.c=c;
        }
    }


    public static boolean isValid(int x, int y, int r, int c){
        return ( x<0 && x>r && y<0 && y>c );
    }
    
    public static void isMaxarea(int[][] arr, int r, int c ){
        int ma;
        Queue<index> q= new LinkedList<>();
        //TODO: s-1 find all ones and store there indexs in queue
        for(int i=0 ;i<r ;i++){
            for(int j=0 ;j<c ;j++){
                if(arr[i][j] == 1){
                    index idx = new index(i, j);
                    q.add(idx);
                }
            }
        }

        while(!q.isEmpty()){
            index idx= q.poll();

            int x=idx.r;    //row
            int y=idx.c;    //col
            //up
            if(isValid(x-1, y, r, c) && arr[x-1][y]==1 ){
                ma++;
            }
        }
    }
    public static void main(String[] args) {
        int arr[][]  = { {0, 0, 1, 1, 0}, {0, 0, 1, 1, 0}, {0, 0, 0, 0, 0}, {0, 0, 0, 0, 1} };
        int r= arr.length;
        int c= arr[0].length;

        isMaxarea(arr, r, c);
    }
}
