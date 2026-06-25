package LinkedList;
class Linkedlist{ // user defined data structure
      Node head; // null
      Node tail; // null
    int size;
    void addAtTail(int val){
        if(tail==null) {
            addAtHead(val);
            return;
        }
            Node temp =  new Node(val);
            tail.next = temp;
            tail = temp;
            size++;
    }
    void addAtHead(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }
         size++;
    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    void deleteAtHead(){
        if(head==null) {
            System.out.println("List is empty");
            return;
        }
        else{
            head = head.next;
        }
        if(head==null){
            tail = null;
        }
    }
   int search(int val){
        if(head==null) return -1;
       Node temp = head;
       int count = 0;
       while(temp!=null){
           if(temp.val == val) return count;
           temp = temp.next;
           count++;
       }
       return -1;
    }
    int get(int idx){
        if(head==null) return -1;
        Node temp = head;
        int count = 0;
        while(temp!=null){
            if(count==idx) return temp.val;
            temp = temp.next;
            count++;
        }
        return -1;
    }
    void insert(int idx, int val){
        if(idx==0) addAtHead(val);
        else if(size<idx || idx<0)  System.out.println("Index out of bound");
       else if(size==idx) addAtTail(val);
       else{
           Node temp = head;
           for(int i = 1; i<idx; i++){
               temp = temp.next;
           }
            Node t = new Node(val);
            t.next = temp.next;
            temp.next = t;
            size++;
        }
    }
    void delete(int idx){
        Node temp = head;
        if(idx<0 || idx>=size) {
            System.out.println("Index out of bound");
            return;
        }
        if(idx==0){
            deleteAtHead(); return;
        }
            for(int i = 1; i<idx; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next; // delete
            if(idx==size-1) tail = temp; // we are deleting tail
            size--;

    }
}
public class LinkedListDataStructure {
    static void main() {
        Linkedlist ll = new Linkedlist();
        ll.addAtHead(9);

//        ll.insert(-1,90);
        ll.deleteAtHead();

        ll.display();

    }
}
