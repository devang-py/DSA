import java.util.*;



public class insert {
    
    //MIN HEAP ----- MINHEAP 
    static class heap{
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data){// O(log(n))
            //step 1 --> add 
            arr.add(data);

            // step 2 -->get indexs of parent and child 
            int x= arr.size()-1; //x is child
            int parIdx = (x-1)/2; //its parent (x-1)/2

            //step 3 --> swap 
            while(arr.get(parIdx) > arr.get(x)){
                int temp = arr.get(x);
                arr.set(x , arr.get(parIdx));
                arr.set(parIdx , temp);

                x= parIdx;
                parIdx = (x-1)/2;
            }
        }

        public int peek(){
            return arr.get(0);
        }

        public void print(){
            System.out.println((this.arr));
        }

        private void heapify(int i){
            int left = 2*i+1;
            int right = 2*i +2;
            int minIdx =i;

            //if left less thaan min swap 
            if(left<arr.size() && arr.get(minIdx) > arr.get(left)){
                minIdx=left;
            }
            // same for right 
            if(right < arr.size() && arr.get(minIdx) > arr.get(right)){
                minIdx=right;
            }

            //if minidx is changed than do swap
            if(minIdx!=i){
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                //than solve the jumbled tree at down due to swap
                heapify(minIdx);
            }



        }
        public int remove(){
            int data = arr.get(0);
            // step 1 --> set 1st <-> last
            int temp = arr.get(0);
            arr.set(0 , arr.get(arr.size()-1));
            arr.set(arr.size()-1 , temp);
            
            //step 2 --> delete last
            arr.remove(arr.size()-1);

            //s-3 --> heapify 
            heapify(0);
            return data;
        }

        public boolean isEmpty(){
            return arr.size()==0;
        }
    }

    public static void main(String[] args) {
        heap h = new heap();
        
        h.add(2);
        h.add(3);
        h.add(4);
        h.add(5);
        h.add(1);
        h.add(0);

        h.print();
        h.remove();

        h.print();

        
    }

}


