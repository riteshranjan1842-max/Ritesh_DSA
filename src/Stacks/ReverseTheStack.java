package Stacks;

import java.util.Stack;

public class ReverseTheStack {
    static void main() {
        //Method 2 : By recursively
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        recurrReverse(st);
        System.out.println(st);
    }
    public static void pushAtBottom(Stack<Integer> st,int ele){
        if(st.size() == 0) {
            st.push(ele); return;
        }
        int top = st.pop();
        pushAtBottom(st,ele);
        st.push(top);
    }
    public static void recurrReverse(Stack<Integer> st){
        if(st.size()<=1) return;
        int top = st.pop();
        recurrReverse(st);
        pushAtBottom(st,top);
    }
}



















// Method 1: ArrayList
//        Stack<Integer> st = new Stack<>();
//        st.push(10); st.push(20); st.push(30); st.push(40);
//        System.out.println(st);
//        int[] arr = new int[st.size()];
//        for (int i = 0; i < arr.length; i++) {
//         arr[i] = st.pop();
//        }
//          for (int i = 0; i <= arr.length-1; i++) {
//          st.push(arr[i]);
//        }
//        System.out.println(st);
