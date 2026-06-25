package LinkedList;

public class DisplayList {
     public static void main(String[] args) {
         Node a = new Node(10); // Head Node
         Node b = new Node(200); //
         Node c = new Node(30); //
         Node d = new Node(40);
         Node e = new Node(50);
         a.next = b;
         b.next = c;
         c.next = d;
         d.next = e;
        // display(a);
         //displayRec(a);
         System.out.println(get(a,2));
     }
     public static int  get(Node head,int n) {
         Node temp = head;
         //Method 2
         for(int i=1;i<=n;i++){
             temp = temp.next;
         }
         return temp.val;
         // Method 1
//         int count = 0;
//        while(temp != null) {
//             if(count==n) return temp.val;
//             temp=temp.next;
//             count++;
//         }
//        return -1;
     }
     public static void displayRec(Node head){
         if(head == null) return;
         // Normal Order
//         System.out.print(temp.val + " ");
//         display(temp.next);
//         System.out.println();
         // Reverse Order
         displayRec(head.next);
         System.out.print(head.val + " ");
     }

     public static void display(Node head) {
         Node temp = head;
         while(temp!= null){
             System.out.print(temp.val + " ");
             temp = temp.next;

     }
}
}