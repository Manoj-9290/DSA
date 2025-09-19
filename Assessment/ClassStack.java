package Assessment;

public class ClassStack {
    public static class Stack {
        private int maxSize;
        private int top;
        private int[] stackArray;
        public Stack(int size) {
            maxSize = size;
            stackArray = new int[maxSize];
            top = -1;
        }
        public void push(int item) {
            if (top < maxSize - 1) {
                stackArray[++top] = item;
                System.out.println(item + " pushed onto stack");
            } else {
                System.out.println("Stack Overflow! Cannot push " + item);
            }
        }
        public int pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow! Cannot pop.");
                return -1;
            }
            return stackArray[top--];
        }
        public int peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty. Cannot peek.");
                return -1;
            }
            return stackArray[top];
        }

        public boolean isEmpty() {
            return top == -1;
        }
        public int size() {
            return top + 1;
        }
        public static void main(String[] args) {
            Stack stack = new Stack(5);
            // Pushing elements onto the stack
            stack.push(10);
            stack.push(20);
            stack.push(30);
            stack.push(40);
            stack.push(50);
            stack.push(60);
            System.out.println("Top element: " + stack.peek());
            System.out.println("Popped: " + stack.pop());
            System.out.println("Popped: " + stack.pop());
            System.out.println("Current stack size: " + stack.size());
            System.out.println("Is stack empty? " + stack.isEmpty());
        }
    }
}
