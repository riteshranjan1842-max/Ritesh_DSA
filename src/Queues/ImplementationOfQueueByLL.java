package Queues;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class Queue {
    Node head;
    Node tail;
    int  size;
    int remove(){

        if(head == null){
            System.out.println("Queue is empty"); return -1;
        }
        int front = head.val;
            head = head.next;
        size--;
        return front;
    }
    void add(int val){
        Node t = new Node(val);
        if(head == null){
            head = tail = t;
        }
        else {
            tail.next = t;
            tail = t;
        }
        size++;
    }
    int peek(){
        if(head == null){
            System.out.println("Queue is empty"); return -1;
        }
        return head.val;
    }
    int size(){
        return size;
    }
    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class ImplementationOfQueueByLL {
    static void main() {
        Queue q = new Queue();
        q.add(10); q.add(20); q.add(30); q.add(40); q.add(50);
        q.display();
        q.remove(); q.display();
        q.remove(); q.display();
        System.out.println(q.peek() +  " " + q.size());
    }
}
