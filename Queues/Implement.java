import java.util.*;
//IMLEMENTING STACKS AND QUEUES USING ONLY DEQUEUE(DOUBLE SIDED QUEUE)
public class Implement{


//STACKS USING DEQUE
    static class Stack{
        Deque<Integer> deque = new LinkedList<>();

        public void add(int data){
            deque.addLast(data);
        }

        public int pop(){
            return deque.removeLast();
        }

        public int peek(){
            return deque.getLast();
        }
    }
 
    //QUEUE USING DEQUE
    static class Queue{
            Deque<Integer> deque = new LinkedList<>();

            public void add(int data){
                deque.addLast(data);
            }

            public int remove(){
                return deque.removeFirst();
            }

            public int peek(){
                return deque.getFirst();
            }
        }

    public static void main(String[] args) {
        

    }
}