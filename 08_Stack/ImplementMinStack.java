
import java.util.Stack;

// ==========================================
// APPROACH 1: MIN STACK USING TWO STACKS
// ==========================================

class MinStackTwoStacks {

    Stack<Integer> st = new Stack<>();
    Stack<Integer> minSt = new Stack<>();

    public void push(int value) {

        st.push(value);

        if (minSt.isEmpty()) {
            minSt.push(value);
        } else {
            minSt.push(Math.min(value, minSt.peek()));
        }
    }

    public void pop() {
        st.pop();
        minSt.pop();
    }

    public int top() {
        return st.peek();
    }

    public int getMin() {
        return minSt.peek();
    }
}


// ==========================================
// APPROACH 2: MIN STACK USING LINKED LIST
// ==========================================

class MinStackLinkedList {

    static class Node {
        int value;
        int min;
        Node next;

        Node(int value, int min) {
            this.value = value;
            this.min = min;
            this.next = null;
        }
    }

    Node head = null;

    public void push(int value) {

        if (head == null) {
            head = new Node(value, value);
        } else {
            int currentMin = Math.min(value, head.min);

            Node newNode = new Node(value, currentMin);

            newNode.next = head;
            head = newNode;
        }
    }

    public void pop() {

        if (head != null) {
            head = head.next;
        }
    }

    public int top() {
        return head.value;
    }

    public int getMin() {
        return head.min;
    }
}


// ==========================================
// DRIVER CODE
// ==========================================

public class ImplementMinStack {

    public static void main(String[] args) {

        // Approach 1: Two Stacks
        System.out.println("Two Stacks Approach:");

        MinStackTwoStacks stack1 = new MinStackTwoStacks();

        stack1.push(-2);
        stack1.push(0);
        stack1.push(-3);

        System.out.println(stack1.getMin());

        stack1.pop();

        System.out.println(stack1.top());
        System.out.println(stack1.getMin());


        // Approach 2: Linked List
        System.out.println("\nLinked List Approach:");

        MinStackLinkedList stack2 = new MinStackLinkedList();

        stack2.push(-2);
        stack2.push(0);
        stack2.push(-3);

        System.out.println(stack2.getMin());

        stack2.pop();

        System.out.println(stack2.top());
        System.out.println(stack2.getMin());
    }
}
