package LinkedList;

class ListNode{
    int val;
    ListNode next;
    ListNode prev;
     ListNode(int val){  this.val = val; }
}
class DLL{
      ListNode head;
      ListNode tail;
      int size = 0;
      void insertAtHead(int val){
          ListNode temp = new ListNode(val);
          if(head == null) head = tail = temp;
          else {
              temp.next = head;
              head.prev = temp;
              head = temp;
          }
          size++;
      }
    void insertAtTail(int val){
        ListNode temp = new ListNode(val);
        if(head == null) head = tail = temp;
        else {
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }
    void deleteAtHead(){
        if(head==null){
            System.out.println("Empty List"); return;
        }
        if(size==1){
           head = tail = null;
        }
        else{
            head = head.next;
            head.prev = null;
        }
        size--;
    }
    void deleteAtTail(){
        if(head==null){
            System.out.println("Empty List"); return;
        }
        else if(size==1){
           head = tail = null;
        }
        else{
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }
    void insert(int idx, int val){
          if(idx<0 || idx>size){
              System.out.println("Invalid Index"); return;
          }
        if(size == 0){
            insertAtHead(val);
        }
        else if(size == idx){
            insertAtTail(val);
        }
        else {
            ListNode a = new ListNode(val);
            ListNode temp = head;
            for (int i = 0; i < idx; i++) {
                temp = temp.next;
            }
            ListNode b = temp.next;
            temp.next = a;
            a.prev = temp;
            a.next = b;
            b.prev = a;
        }
        size++;
    }
    void display(){
          ListNode temp = head;
          while(temp!=null){
              System.out.print(temp.val + " ");
              temp = temp.next;
          }
        System.out.println();
    }
    void displayReverse(){
          ListNode temp = tail;
          while(temp!=null){
              System.out.print(temp.val + " ");
              temp = temp.prev;
          }
        System.out.println();
    }
}
public class DoublyLinkedListClass {
    static void main() {
         DLL list = new DLL();
         list.insertAtHead(1);
         list.insertAtHead(2);
         list.insertAtHead(3);
         list.insertAtHead(4);
         list.insertAtHead(5);
         list.displayReverse();
         list.deleteAtTail();
         list.display();

    }
}
