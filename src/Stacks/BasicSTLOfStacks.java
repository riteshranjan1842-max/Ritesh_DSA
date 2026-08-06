package Stacks;

import java.util.Stack;

public class BasicSTLOfStacks {
    static void main() {
        Stack<String> st = new Stack<>();
        st.pop(); // Empty Stack Exceptions or underflow
        st.push("Khushi");
        st.push("Ritesh");
        st.push("Ranjan");
        st.push("umesh");
        st.push("rohit");
        System.out.println(st.size());
        System.out.println(st);  // A.S = O(n)

        st.pop();
        System.out.println(st.size() + " " + st);
        System.out.println(st.peek());
        System.out.println(st.pop());    // It returns the topmost element and then remove it
        String s = st.pop();

    }
}
