package BinaryTrees;

import java.util.LinkedList;
import java.util.Queue;

class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
class Pair{
    Node node;
    int level;
    Pair(Node node, int level){
        this.node = node;
        this.level = level;
    }
}
public class Implementation {
    static void main() {
        //      3
        //   4    2
        // -1 1  6 9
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
        display(a);
        System.out.println();
        dfs(a);
//        for (int i=0; i<level(a); i++){ // 0(n^2)
//            kThLevel(a, 0,i);
//            System.out.println();
//        }
       // kThLevel(a,0,2);
       // displayLevelOrderTraversal(a);
        //display(a);
//        System.out.println(prod(a));
//        System.out.println(max(a));
//        System.out.println(min(a));
//        System.out.println(level(a));
    }
    private static void display(Node root){
        if(root == null) return;
        System.out.print(root.val + " ");
        display(root.left);  // left ki saari values ko print kar dega
        display(root.right);
        // right ki saari values ko print kar dega
    }
    public static int sum(Node root){
        if(root == null) return 0;
        int leftSum = sum(root.left);
        int rightSum = sum(root.right);
        return leftSum + rightSum + root.val;
    }
    public static int prod(Node root){
        if(root == null) return 1;
        if(root.val == 0) return 1;
        int leftProd = prod(root.left);
        int rightProd = prod(root.right);
        return leftProd * rightProd * root.val;
    }
    public static int max(Node root){
        if(root == null) return Integer.MIN_VALUE;
        int leftMax = max(root.left);
        int rightMax = max(root.right);
        return Math.max(root.val,Math.max(leftMax, rightMax));
    }
    public static int min(Node root){
        if(root == null) return Integer.MAX_VALUE;
        int leftMin = min(root.left);
        int rightMin = min(root.right);
        return Math.min(root.val,Math.min(leftMin, rightMin));
    }
    public static int level(Node root){
        if(root == null) return 0;
        int left = level(root.left);
        int right = level(root.right);
         return Math.max(left,right) + 1;
    }
    public static void displayLevelOrderTraversal(Node root){
        Queue<Node> q = new LinkedList<Node>();
        q.add(root);
        while(q.size() > 0){
            Node front = q.remove();
            System.out.print(front.val + " ");
            if(front.left != null) q.add(front.left);
            if(front.right != null) q.add(front.right);
        }
        System.out.println();
    }
    public static void levelOrderLinewise(Node root){
        Queue<Pair> q = new LinkedList<>();
        int currLevel = 0;
        q.add(new Pair(root,0));
        while(q.size() > 0){
            Pair front = q.remove();
            Node node = front.node;
            int level = front.level;
            if(front.level != currLevel){
                currLevel++;
                System.out.println();
            }
            System.out.print(front.node.val + " ");
            if(node.left != null) q.add(new Pair(node.left,level+1));
            if(node.right != null) q.add(new Pair(node.right,level+1));
        }
        System.out.println();
    }
   public static void kThLevel(Node root,int level,int k){
        if(root == null) return;
        if(level == k){
            System.out.print(root.val + " ");
        }
        kThLevel(root.left,level+1,k);
        kThLevel(root.right,level+1,k);
    }
    public static boolean BalancedBT(Node root){
        if(root == null) return true;
        boolean left = BalancedBT(root.left);
        boolean right = BalancedBT(root.right);
        return left && right;
    }
    public static void dfs(Node root){
        if(root == null) return;
        System.out.print(root.val + " ");
        dfs(root.right);
        dfs(root.left);
    }
}
