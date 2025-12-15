class Stack {
    int[] stack;
    int top;
    int size;

    // Constructor
    Stack(int size) {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    // PUSH
    void push(int value) {
        if (top == size - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = value;
    }

    // POP
    int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return stack[top--];
    }

    // PEEK / TOP
    int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    // ISEMPTY
    boolean isEmpty() {
        return top == -1;
    }
}
public class StackUsingArray {
    public static void main(String[] args) {
        Stack s = new Stack(5);

        s.push(10);
        s.push(20);

        System.out.println("Top: " + s.peek());
        System.out.println("Popped: " + s.pop());
        System.out.println("Is Empty? " + s.isEmpty());
    }
}

