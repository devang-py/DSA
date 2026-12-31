public class stackLL{
    static class Node{

        int data;
        Node next;
        //constructor--
        Node(int data){
            this.data = data;
            this.next = null;
        }

    }

    static class Stack{
        static Node head = null;

        //check empty ----------------
        public static Boolean IsEmpty(){
            return head == null;
        }

        //push-------------------------
        public static void push(int data){
            Node newnode = new Node(data);
            if(IsEmpty()){
                head = newnode ;
                return;
            }

            newnode.next = head;
            head = newnode;
        }

        //pop---------------------------
        public static int pop(){
            if(IsEmpty()){
                return-1;
            }

            int top = head.data;
            head = head.next;
            return top;
        }

        //peek -------------------------------
        public static int peek(){
            if(IsEmpty()){
                return-1;
            }
            int val = head.data;
            return val;
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(0);
        s.push(1);
        s.push(2);

        int delval =s.pop();
        System.out.println(delval);
    }
}