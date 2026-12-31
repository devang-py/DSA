package hw1;
import java.util.*;

public class rottenApple{

    static class Ele{
        int x=0;//row
        int y=0;//col

        Ele(int x,int y){
            this.x=x;
            this.y=y;
        }
    };  

    //TODO: check if the index is valid or not
    public static boolean isValid(int x , int y, int  r ,int c){
        if(x<r && x>=0 && y<c && y>=0)
            return true;
        else
            return false;
    }


    //this funcction check if there are fresh oranges after the time passed 
    public static boolean checlAll(int[][] arr , int r, int c){
        for(int i=0 ;i<r; i++){
            for(int j=0 ; j<c ;j++){
                if(arr[i][j] == 1)
                    return false;
            }
        }
        return true;
    }

    public static void isAllRotten(int[][] arr, int r, int c){
        Queue<Ele> q= new LinkedList<>();
        //TODO:  step 1 - find all the rotten orange and add in queue
        for(int x=0 ;x<r ;x++){
            for(int y=0 ;y<c ;y++){
                if(arr[x][y] ==2){
                    Ele e= new Ele(x, y);
                    q.add(e);
                }
            }
        }

        //TODO: step-2 bfs
        while(!q.isEmpty()){
            Ele e = q.poll();
            //check now 
            int x= e.x;
            int y=e.y;

            //TODO: step -3 rott the oranges 
            //up
            if(isValid(x+1, y, r, c)&& arr[x+1][y] == 1){
                arr[x+1][y] =2;
                q.add(new Ele(x+1, y));  //FIXME: oranges are rotted now so u need to add them in queue too 
            }
            //down
            if(isValid(x-1, y, r, c)&& arr[x-1][y] == 1){
                arr[x-1][y] =2;
                q.add(new Ele(x-1, y));
            }
            //right
            if(isValid(x, y+1, r, c)&& arr[x][y+1] == 1){
                arr[x][y+1] =2;
                q.add(new Ele(x, y+1));
            }
            //left
            if(isValid(x, y-1, r, c)&& arr[x][y-1] == 1){
                arr[x][y-1] =2;
                q.add(new Ele(x, y-1));
            }
        }
        
        //TODO: s-4 check if all are rotted
        if(checlAll(arr , r, c)){
            System.out.println("All oranges rotted");
        }else{
            System.out.println("All oranges are not rotted");
        }
    }

    public static void main(String[] args) {

        //0 -> empty space
        //1 -> fresh orange
        //2 -> rotted orange
        int[][] arr = { {2, 1, 0, 2, 1},
                        {0, 0, 1, 2, 1},
                        {1, 0, 0, 2, 1}};

        // if you want to check then replace the bottom left 1 with 2 which is isolated by 0
        int r=arr.length;
        int c=arr[0].length;

        isAllRotten(arr , r,c);

    }
}