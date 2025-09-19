package Assessment;

public class MyStack {
        private int[] stack;
        private int top;
        private final int capacity;

        // Constructor
        public MyStack(int size) {
            stack = new int[size];
            capacity = size;
            top = -1;
        }

        // Push element
        public void push(int x) {
            if (top == capacity - 1) {
                System.out.println("Stack Overflow!");
                return;
            }
            stack[++top] = x;
        }

        // Pop element
        public int pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow!");
                return -1;
            }
            return stack[top--];
        }

        // Peek top element
        public int peek() {
            if (isEmpty()) {
                System.out.println("Stack Empty!");
                return -1;
            }
            return stack[top];
        }

        // Check if empty
        public boolean isEmpty() {
            return top == -1;
        }

        // Size
        public int size() {
            return top + 1;
        }

        // Main method to test
        public static void main(String[] args) {
            MyStack s = new MyStack(5);
            s.push(10);
            s.push(20);
            s.push(30);
            System.out.println("Top: " + s.peek()); // 30
            System.out.println("Popped: " + s.pop()); // 30
            System.out.println("Size: " + s.size());  // 2
        }
}
