public class linkedList{
    
    public static class Node{
        //properties
        int data ;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }

    }


    public static Node head ;
    public static Node tail ;
    public static int size=0;

    // addfirst(adds node at first) :: time complexity of O(1)---------------------------------------------------------------
    public void addFirst(int data){

        //step-1 : create a new node 
        Node newNode = new Node(data);
        size++;//for size
        //if the list is empty ------
        if(head == null){
            head = tail = newNode;
            return ;
        }
        //step-2 : connect the head of existing ones
        newNode.next = head ;
        //step-3 : define newnode as new head 
        head = newNode;

    }

    //addLast (add node at last) :: time complexity O(1)----------------------------------------------------------------------------
    public void addLast(int data){

        //step-1 : create a node 
        Node newNode = new Node(data);
        size++;//for size
        //if the list is empty -----
        if(head == null){
            head = tail = newNode; 
        }
        //step-2 :connect the tail to new node
        tail.next = newNode;
        //step-3 : make the new created node tail
        tail = newNode;

    }

    // print the list ---------------------------------------------------------------------------------------------
    public void Print(){

        Node temp = head;
        if(temp == null){
            System.out.println("LinkedList is empty");
            return;
        }
        while(temp != null){
            System.out.print(temp.data + "-> ");
            temp = temp.next;
        }
        

    }

    // add value at index :: time comlexity O(n)-------------------------------------------------------------------------
    public void addAtIndex(int index , int data){

        //if index is 0
        if(index==0){
            addFirst(data);
            return ;
        }
        
        Node newNode = new Node(data);
        size++;//for size
        Node temp=head ;
        //find the ondex of the prev list
        int i=0;
        while(i<index-1){
            temp = temp.next;
            i++;
        }
        //connect to the next one
        newNode.next = temp.next;
        //connect prviois to newnode
        temp.next = newNode;

    }

    //remove the first element ----------- time complexity : O(1)----------------------------------------------------------
    public int RemoveFirst(){
        //making next node as head 
        //current head will be deleted by GC

        if(head.next == null){
            head = null;
            return 0;
        }

        int DltData = head.data;
        head = head.next;
        size--;
        return DltData;
    }

    //remove the last from ll ------ ------------------------------------------------------------------------------
    public int RemoveLast(){
        //making a temperory node of linkedlist
        Node prev = head;

        if(size==0){
            System.out.println("ll is empty");
            return 0;
        }else if(size ==1){
            int dltData = head.data;
            head =null;
            return dltData;
        }
        //for size > 1
        for(int i=1 ; i<size-1 ; i++){
            prev = prev.next;
        }
        int delDta =tail.data;
        tail =prev;
        prev.next = null;
        return delDta;
    }

    //recursive search it takes time comx of : O(n)
    public int RecSearch( Node temp ,int key){
        if(temp.next ==null){
            return -1;
        }

        if(temp.data == key){
            return 0;
        }

        int Idx = RecSearch(temp.next , key);
        if(Idx == -1){  
            return -1;
        }

        return Idx+1;
    }

    //detect the cycle-------------------------------
    public static boolean Iscycle(){
        Node fast = head ;
        Node slow = head ;
        
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast = fast.next.next;
            if(slow == fast ){
                return true;
            }
        }

        return false ;
    }

    public static void Remove(Node slow , Node fast){
        Node prev = null;
        // increase both by one 
        while(slow!=fast){
            slow = slow.next;
            fast= fast.next;
            prev = fast ;
        }
        prev.next = null;
        return;
    }

    // remove the cycle 
    public static void RemoveCycle(){
        Node fast = head ;
        Node slow = head ;
        
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast = fast.next.next;
            if(slow == fast ){
                //replace slow with head 
                slow = head ;
                Remove(slow , fast);
                break;
            }
        }

    }

    public void DeleteNth(int n){
        // calculates the size
        int sz=0;
        Node temp=head;
        while(temp != null){
            temp = temp.next;
            sz++;
        }
        //if its to remove (last) from last means first 
        if(n == sz){
            head = head.next;
            return;
        }
        //position of deleting node
        int iToFind=sz-n;
        int i=0;
        Node prev =head;
        while(i<iToFind){
            prev=prev.next;
        }
        prev.next = prev.next.next;
        return;
    }

    public Node getMid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next != null){
            slow = slow.next;//+1
            fast = fast.next.next;//+2
        }

        return slow;
    }

    public boolean isPalindrom(){
        //for single or empty node  
        if(head == null || head.next ==null){
            return true;
        }

        //step-1 : find the mid 
        Node mid = getMid(head);
        //step-2 : reverse the 2ndhalf
        Node prev=null;
        Node curr = mid;
        Node next;

        while(curr!= null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        //step-3 :compare 1st half and 2nd hald
        Node rightHead=prev;
        Node leftHead = head;

        while(rightHead !=null){

            if(rightHead.data != leftHead.data){
                return false;
            }
            rightHead=rightHead.next;
            leftHead = leftHead.next;
        }

        return true;
    }

    private Node getMidforMS(Node head){
        Node slow=head ;
        Node fast = head.next;
        while(fast!= null || fast.next != null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    private Node Merge(Node head1 , Node head2){
        Node MergedLL = new Node(-1);
        Node temp = MergedLL;

        while(head1!=null &&head2!=null){
            if(head1.data<=head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
        }

        //now for remaining elements of ll 
        while(head1!=null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while(head2 !=null){
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;  
        } 

        return MergedLL.next;
    } 

    public Node MergeSort(Node head){
        //base case 
        if(head ==null || head.next == null){
            return head;
        }
        // find mid ----
        Node mid = getMidforMS(head);

        //call ms for right and left ----
        Node righthead = mid.next;
        mid.next = null;

        Node newLeft = MergeSort(head);
        Node newRight = MergeSort(righthead);
        //merge 
        return Merge(newLeft,newRight);
    }

    public void ZigZag(){
        //find mid 
        Node slow=head;
        Node fast =head.next;
        while(fast!=null && fast.next!= null){
            slow = slow.next;
            fast=fast.next.next;
        }
        Node mid =slow;
        //reverse 2nd half

        Node curr=mid.next;
        mid.next = null;
        Node next;
        Node prev=null;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        Node left= head;
        Node right= prev;
        Node nextL , nextR;

        while(left!=null && right!=null){
            nextL=left.next;
            left.next=right;
            nextR=right.next;
            right.next=nextL;

            right=nextR;
            left=nextL;
        }
    }


    public static void main(String[] args) {
        linkedList ll = new linkedList();
        // ll.addFirst(0);
        // ll.addFirst(1);
        // ll.addFirst(2);
        // ll.addLast(3);
        // ll.addAtIndex(2,0);

        // head = new Node(1);
        // head.next = new Node(2);
        // head.next.next= new Node(1);
        // head.next.next.next = head ;

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(2);
        ll.addFirst(1);

        ll.Print();
        System.out.println(ll.isPalindrom());
        
        // System.out.println("the size is :" + ll.RecSearch(head, 0) );
        // int r = ll.RemoveLast();
        // System.out.println("data of deleted node was : " + r);
        // ll.Print();

        
    }

}