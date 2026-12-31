public class chocola {
    public static void main(String[] args) {
        int verCuts[] = {4,3,2,1,1};
        int horiCuts[] = {4,2,1};
        int hp=1,vp=1;

        int cost =0;
        int i=0 , j=0;//i for vertical cuts && j for horizontal cuts

        while(i < verCuts.length && j < horiCuts.length){
            if(verCuts[i] >= horiCuts[j]){
                cost += verCuts[i] * hp;
                vp++;
                i++;
            }else{
                cost += horiCuts[j] * vp;
                hp++;
                j++;
            }
        }

        while(i < verCuts.length){
            cost += verCuts[i++] * hp;
        }

        while(j < horiCuts.length){
            cost += horiCuts[j++] * vp;
        }

        System.out.println("total cost for all the cuts will be : " + cost );
    }
}
