import java.util.ArrayList;

public class indianCOins {
    public static void main(String[] args) {
        int prices[] ={1,2,5,10,20,50,100,500,2000};
        ArrayList<Integer> val = new ArrayList<>();
        int amount =2000;
        int track=amount;
        int ans=0;

        for(int i=prices.length-1 ; i>=0 ; i--){
            if(track >= prices[i]){
                while (prices[i] <= track && track!=0) {
                    ans++;
                    track-= prices[i];
                    val.add(prices[i]);
                }
            }
        }

        System.out.println("the value of coins added ia : " + ans + " \n the values are: " +val);
    }
}
