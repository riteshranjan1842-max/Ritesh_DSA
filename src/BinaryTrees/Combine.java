package BinaryTrees;
class Quad{
     int max;
     int min;
     int size;
     int sum;
    Quad(int max, int min, int size, int sum){
        this.max = max;
        this.min = min;
        this.size = size;
        this.sum = sum;
    }
    void display(){
        System.out.print(this.max+" ");
        System.out.print(this.min+" ");
        System.out.print(this.size+" ");
        System.out.print(this.sum+" ");

    }
}
public class Combine {
    static void main() {
        Node a = new Node(3);  // root node
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(6);
        Node g = new Node(9);
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;
        Quad q = combine(a);
        q.display();


    }
    static Quad combine(Node root){
        if(root == null) return new Quad(Integer.MIN_VALUE,Integer.MAX_VALUE,0,0);
        Quad lst = combine(root.left);
        Quad rst = combine(root.right);
        int max = Math.max(root.val,Math.max(lst.max,rst.max));
        int min = Math.min(root.val,Math.min(lst.min,rst.min));
        int size = 1 + lst.size + rst.size;
        int sum =root.val +  lst.sum + rst.sum;
        return new Quad(max,min,size,sum);
    }
}
