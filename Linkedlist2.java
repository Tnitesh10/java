import java.util.*;
public class Linkedlist2 {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;
    public static boolean isCycle(){
        Node slow =head;
        Node fast=head;
        

        while(fast != null&& fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow == fast){
                return true;// cycle exists
            }
        }
        return false;  //cycle does nt exist
    }


    public static void removeCycle(){
        //detect cycle
        Node slow = head;
        Node fast= head;
        boolean cycle=false;
        while(fast!=null && fast.next !=null){
            slow= slow.next;
            fast=fast.next.next;
            if(fast==slow){
                cycle=true;
                break;
            }
        }
        if(cycle==false){
            return;
        }
        //find meeting point
        slow=head;
        Node prev=null;
        while(slow !=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;

        }
        //remove cycle->last.next=null
        prev.next=null;
    }



    // merge sort

    private Node getMid(Node head){
        Node slow=head;
        Node fast=head.next;
        while(fast !=null && fast.next !=null){
            slow =slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    private Node merge(Node head1,Node head2){
        Node mergedLL = new Node(-1);
        Node temp= mergedLL;

        while(head1 !=null && head2 !=null){
            if(head1.data <=head2.data){
                temp.next=head1;
                head1=head.next;
                temp=temp.next;
            }else{
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
        }
        while(head1!=null){
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;

        }
        while(head2!=null){
            temp.next=head2;
                head2=head2.next;
                temp=temp.next;
        }
        return mergedLL.next;
            
    }

    public Node mergeSort(Node head){
        if(head == null || head.next ==null){
            return head;
        }
///find mid
        Node mid= getMid(head);
        //left&rightMS
        Node rightHead=mid.next;
        mid.next=null;
        Node newLeft=mergeSort(head);
        Node newRight=mergeSort(rightHead);

//merge
        return merge(newLeft,newRight);
    }





    public void zigzag(){
        // find mid 
        Node slow=head;
        Node fast=head.next;
        while(fast !=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;

        // reverse 2nd half
        Node curr = mid.next;
        mid.next=null;
        Node prev=null;
        Node next;

        while(curr !=null){
            next=curr.next;
            prev=curr;
            curr= next;
        }
        Node left=head;
        Node right=prev;
        Node nextL,nextR;

        //alt merge-zig-zag merge
        while(left !=null&& right !=null){
            nextL=left.next;
            left.next=right;
            nextR=right.next;
            right.next=nextL;

            left = nextL;
            right=nextR;
        }
    }




     
    public static void main (String args[]){
        Linkedlist ll=new Linkedlist();
        // ll.addFirst(1);
        // ll.addFirst(2);
        // ll.addFirst(3);
        // ll.addFirst(4);
        // ll.addFirst(5);

        // ll.print();
        // ll.head=ll.mergeSort(ll.head);
        // ll.print();


        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);

        ll.print();
        ll.zigzag();
        ll.print();













    //     head=new Node(1);
    //     Node temp=new Node(2);
    //     head.next=temp;
    //     head.next.next=new Node(3);  
    //    head.next.next.next=temp;
    //     System.out.println(isCycle());
    //     removeCycle();
    //     System.out.println(isCycle());
          
    }
}
