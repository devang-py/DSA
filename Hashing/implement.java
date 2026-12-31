import java.util.*;

public class implement{
    //given ----------------------------------------------------------------------------------
    static class HashMap<K,V>{//generic -- undefined data type can work as any data type ad user
        private class Node{
            K key;
            V value;

            public Node(K key , V value){
                this.key=key;
                this.value=value;
            }
        }

        private int n;//number of nodes
        private int N;//size of bucket array
        //private int arr[]; -- to clear confusions 
        private LinkedList<Node> buckets[];

        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N=4;
            //int arr = new int[];
            this.buckets = new LinkedList[4];
            for(int i=0 ;i<4;i++){
                this.buckets[i] = new LinkedList<>();
            }
        }
    //-----------------------------------------------------------------------------------

        private int hashfunction(K key ){
            int hc = key.hashCode();
            return Math.abs(hc) % N;
        }

        private int SearchInLL(K key , int bi){
            LinkedList<Node> ll = buckets[bi];
            int di =0;
            for(int i=0 ; i<ll.size() ; i++){
                Node node = ll.get(i);
                if(node.key == key){
                    return di;
                }
                di++;
            }

            return -1;
        }

        private void rehash(){
            LinkedList<Node> oldbucket[] = buckets;
            buckets = new LinkedList[N*2];
            N=N*2;
            //initializing --- 
            for(int i=0 ; i<buckets.length ; i++){
                buckets[i] = new LinkedList<>();
            }

            //nodes --> add in bucket
            for(int i=0 ; i<oldbucket.length ;i++){
                LinkedList<Node> ll = oldbucket[i];
                for(int j=0 ; j<ll.size() ;j++){
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }

        }

        public void put( K key , V value){

            int bi = hashfunction(key);// this can be only between 0 to size so we wrap it aorund using mod
            int di = SearchInLL(key , bi);

            if(di != -1){
                buckets[bi].get(di).value = value;
            }else{
                buckets[bi].add(new Node(key, value));
                n++;
            }
            //check lambda 
            double lambda = n/N;
            if(lambda > 2.0){
                rehash();
            }

        }

        public boolean containsKey(K key){
            int bi = hashfunction(key);// this can be only between 0 to size so we wrap it aorund using mod
            int di = SearchInLL(key , bi);

            if(di != -1){
                return true;
            }else{
                return false;
            }
        }

        public V get(K key){
            int bi = hashfunction(key);// this can be only between 0 to size so we wrap it aorund using mod
            int di = SearchInLL(key , bi);

            if(di != -1){
                Node node =buckets[bi].get(di);
                return node.value;
            }else{
                return null;
            }
        }

        public V remove(K key){
            int bi = hashfunction(key);// this can be only between 0 to size so we wrap it aorund using mod
            int di = SearchInLL(key , bi);

            if(di != -1){
                V DelVal= buckets[bi].get(di).value;
                buckets[bi].remove(di);
                n--;
                return DelVal;
            }else{
                return null;
            }
        }

        public ArrayList<K> KeySet(){
            ArrayList<K> keys= new ArrayList<>();
            
            for(int i=0 ;i<buckets.length ; i++){
                for(Node node : buckets[i]){
                    keys.add(node.key);
                }
            }

            return keys;
        }
    }

    public static void main(String[] args) {
        HashMap<String , Integer> hm = new HashMap<>();
        hm.put("china", 50);
        hm.put("india", 100);
        hm.put("usa" , 300);

        System.out.println(hm.get("china"));
        System.out.println(hm.KeySet());

        hm.remove("usa");
        System.out.println(hm.KeySet());
    }
}