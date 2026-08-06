package Stacks;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class MyStack{
    Node head;
    int len;
    int peek() throws Exception{
        if(head==null){
            throw new Exception("Stack is empty");
        }
        return head.val;
    }
    int pop() throws Exception{  // Delete at head
        if(head==null){
            throw new Exception("Stack underflow error");
        }
        int x = head.val;
        head = head.next;
        len--;
        return x;

    }
    void push(int x){// Add at head
        if(head==null){
            head = new Node(x);
            len++;
            return;
        }
        Node temp = new Node(x);
        temp.next = head;
        len++;
        head = temp;
    }
    int size(){
        return len;
    }
    void display() throws Exception{
        if(head==null){
            throw new Exception("Stack is empty");
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class LLImplementationOfStack {
    static void main() throws Exception{
        MyStack st = new MyStack();
//        st.push(1);
//        st.push(2);
//        st.push(3);
//        st.push(4);
        st.display();
        System.out.println(st.size());
        st.pop();
        st.display();
        System.out.println(st.size());
    }
}
