imprt.java.util.*;

public class Node{
  int data;
  Node next;
  Node(int i){
    this.data=i;
  }
} 


class LinkedList{
  Node head;

  public void insert(int val){
    Node node=new Node(val);
    if (head==null){
      head=node;
      return;
    }
    Node current =head;
    while(current.next!=null){
      current =current.next;
    }
    current.next=node;
  }

  public void print(){
    Node current =head;
    while(current!=null){
      System.out.print(current.data+" ");
      current=current.next;
    }
  }

  public void deletelast(){
    if (head==null){
      return;
    }
    if (head.next==null){
      head=null;
      return;
    }

    Node current =head;
    
    while(current.next.next!=null){
      
      current=current.next;
    }
    current.next=null;
  }

  public void deleteFromLast(int index){
    if (head==null){
      return;
    }
    Node slow=head;
    Node fast=head;
    for(int i=0;i<index;i++){
      if(fast==null)return;
      fast=fast.next;
    }
    if (fast==null){
      head=head.next;
      return;
    }
    while (fast.next!=null){
      fast=fast.next;
      slow=slow.next;
    }
    slow.next=slow.next.next;
  }

  public void insertAtHead(int val){
    Node node=new Node(val);
    node.next=head;
    head=node;
  }

  public void insertAt(int index,int val){
    Node node= new Node(val);
    if(index==0){
      node.next=head;
      head=node;
      return;
    }
    Node current=head;
    for (int i =0;i<index-1;i++){
      if (current==null){
        System.err.println("Entered index is out of scope");
        return;
      }
      current=current.next;
    }
    
    node.next=current.next;
    current.next=node;
  }

  public void deleteAt(int index){
    if (head==null){
      return;
    }
    if (index==0){
      head=head.next;
      return;
    }
    Node current=head;
    for (int i=0;i<index-1;i++){
      if (current.next==null){
        System.err.println("Entered index is out of scope");
        return;
      }
      current=current.next;
    }
    if (current.next==null){
        System.err.println("Entered index is out of scope");
        return;
      }
    current.next=current.next.next;
  }
  public int search (int key){
    Node current=head;
    int curr=0;
    while (current !=null){
      if (current.data==key){
        return curr;
      }
      curr++;
      current=current.next;
    }
    return -1; //if not found
  }

  public int length(){
    Node current=head;
    int len=0;
    while (current!=null){
      len++;
      current=current.next;
    }
    return len;
  }
  // public void swap(int x,int y){
  //   Node xNode=null;
  //   Node yNode=null;
  //   Node current=head;
  //   while (current.next!=null){
  //     if (current.next.data==x){
  //       xNode=current;
  //       break;
  //     }
  //     current =current.next;
  //   }
  //   if (xNode==null){
  //     return;
  //   }
  //   current=head;
  //   while (current.next!=null){
  //     if (current.next.data==y){
  //       yNode=current;
  //       break;
  //     }
  //     current =current.next;
  //   }
  //   if (yNode==null){
  //     return;
  //   }
  //   Node temp=xNode;

  // }

    public void reverse(){
      LinkedList newlist=new LinkedList();
      Node current =head;
      while (current !=null){
        newlist.insertAtHead(current.data);
        current=current.next;
      }
      head=newlist.head;
    }

    public void reverseInPlace(){
      Node prev=null;
      Node current=head;
      
      
      while(current!=null){
        Node next=current.next;
        current.next=prev;
        prev=current;
        current=next;
      
      }
      head=prev;
    }

    public Node middle(){
      if (head==null || head.next==null ){
        return head ;
      }
      Node slow=head;
      Node fast =head;
      while (fast.next!=null&& fast.next.next!=null ){
        fast=fast.next.next;
        slow=slow.next;
      }
      return slow;
    }

    public boolean isCyclic(){
      if (head==null){
        return false;
      }
      Node fast=head;
      Node slow=head;
      while (fast!=null&& fast.next!=null){
        fast=fast.next.next;
        slow=slow.next;
        if (fast==slow){
          return true;
        }
      }
      return false;
    }

    public Node nodeFromLast(int k){ //k=1 means last node 
      if (head==null){
        return head;
      }
      Node fast= head;
      Node slow=head;
      for (int i=0;i<k;i++){
        if (fast ==null){
          return null;
        }
        fast=fast.next;
      }
      while(fast!=null){
        fast=fast.next;
        slow=slow.next;
      }
      return slow;

    }

    public void reverseFrom(int index){
      Node dummy=new Node();
      dummy.next=head;
      Node temp=dummy;
      for (int i=0;i<index;i++){
        temp=temp.next;
      }
      Node curr=temp.next;      
      Node prev=null;
      Node nxt=curr;

      while (curr!=null){
        nxt=curr.next;
        curr.next=prev;
        prev=curr;
        curr=nxt;
      }
      temp.next=prev;
      head=dummy.next;
    }

    public boolean isPalindrom(){
      Node fast=head;
      Node middle=head;
      while (fast.next!=null&&fast.next.next!=null){
        fast =fast.next.next;
        middle=middle.next;
      }
      Node tempptr=middle.next;
      LinkedList temp=new LinkedList();
      while (tempptr!=null){
        temp.insertAtHead(tempptr.data);
        tempptr=tempptr.next;
      }
      tempptr=temp.head;
      Node current=head;
      while (tempptr!=null) {
        if (tempptr.data!=current.data){
          return false;
        }
        tempptr=tempptr.next;
        current=current.next;
        
      }
      return true;
    }

    public void isPalindromInPlace(){
      if (head==null|| head.next==null){
        return true;
      }
      Node slow=head;
      Node fast=head;
      int middle=0;
      while (fast.next!=null&& fast.next.next!=null){
        fast=fast.next.next;
        slow=slow.next;
        middle++;
      }
      slow=slow.next;
      middle++;
      reverseFrom(middle);
      Node curr=head;
      while (slow!=null){
        if (curr.data!=slow.data){
          return false;
        }
        curr=curr.next;
        slow=slow.next;
      }
      reverseInPlace(middle);
      return true;
    }

    public void deleteDuplicates() {
        if(head==null||head.next==null)return ;
        ListNode dummy=new ListNode(-200);
        dummy.next=head;
        ListNode temp=dummy;
        ListNode nxt;
        ListNode curr=head;
        ListNode prev=dummy;
        while(curr!=null){
            nxt=curr.next;
            if(nxt!=null)
            {
                if(prev.val==curr.val|| curr.val==nxt.val){
                prev=curr;
                curr=nxt;
                continue;
                }
            }
            else if(prev.val==curr.val){
                prev=curr;
                curr=nxt;
                
                }
            temp.next=curr;
            temp=temp.next;
            prev=curr;
            curr=nxt;            
        }

        head=dummy.next;

    }

    
    // better approch
//     public ListNode deleteDuplicates(ListNode head) {
//     if (head == null) return null;

//     ListNode dummy = new ListNode(0);
//     dummy.next = head;
//     ListNode prev = dummy;

//     while (head != null) {
//         if (head.next != null && head.val == head.next.val) {
//             // Skip all nodes with this value
//             while (head.next != null && head.val == head.next.val) {
//                 head = head.next;
//             }
//             prev.next = head.next; // unlink duplicates
//         } else {
//             prev = prev.next; // move prev forward
//         }
//         head = head.next;
//     }

//     return dummy.next;
// }
}



// insert(int val): Inserts a node with the given value at the end of the list.
    
// print(): Prints all elements of the linked list.

// deletelast(): Deletes the last node of the list.

// deleteFromLast(int index): Deletes the node at the given index from the end (index = 0 means last node).

// insertAtHead(int val): Inserts a new node with the given value at the beginning of the list.

// insertAt(int index, int val): Inserts a new node with the given value at the specified index.

// deleteAt(int index): Deletes the node at the specified index.

// search(int key): Searches for a value and returns its index, or -1 if not found.

// length(): Returns the total number of nodes in the list.

// reverse(): Reverses the list by creating a new reversed list.

// reverseInPlace(): Reverses the linked list in place (without extra space).

// middle(): Returns the middle node of the list.

// isCyclic(): Checks whether the list contains a cycle using fast/slow pointers.

// nodeFromLast(int k): Returns the kth node from the end (k = 1 means last node).

// reverseFrom(int index): Reverses the list starting from the given index to the end.

// isPalindrom(): Checks if the list is a palindrome using an extra reversed list.

// isPalindromInPlace(): Checks if the list is a palindrome by reversing the second half in place.
public class Ll{
  
  public static void main (String [] args ){

  }
}