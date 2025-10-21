import java.util.*;

class Stack {
    private int top;
    private char[] stackArray;
    private int maxSize;

    public Stack(int size) {
        maxSize = size;
        stackArray = new char[maxSize];
        top = -1;
    }

    public void push(char c) {
        if (top == maxSize - 1)
            System.out.println("Stack Overflow!");
        else
            stackArray[++top] = c;
    }

    public char pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow!");
            return '\0';
        } else
            return stackArray[top--];
    }

    public char peek() {
        if (isEmpty())
            return '\0';
        else
            return stackArray[top];
    }

    public boolean isEmpty() {
        return (top == -1);
    }
}


class ExpressionConverter {

    private int precedence(char ch) {
        switch (ch) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
        }
        return -1;
    }


    public String infixToPostfix(String exp) {
        StringBuilder result = new StringBuilder();
        Stack stack = new Stack(exp.length());

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (Character.isLetterOrDigit(c))
                result.append(c);
            else if (c == '(')
                stack.push(c);
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(')
                    result.append(stack.pop());
                stack.pop();
            } else {
                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek()))
                    result.append(stack.pop());
                stack.push(c);
            }
        }

        while (!stack.isEmpty())
            result.append(stack.pop());

        return result.toString();
    }


    private String reverse(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public String infixToPrefix(String exp) {
        exp = reverse(exp);
        char[] chars = exp.toCharArray();

        // Swap parentheses
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '(')
                chars[i] = ')';
            else if (chars[i] == ')')
                chars[i] = '(';
        }

        String postfix = infixToPostfix(new String(chars));
        return reverse(postfix);
    }
}


class QueueArray {
    private int front, rear, size;
    private String[] queue;

    public QueueArray(int capacity) {
        size = capacity;
        queue = new String[size];
        front = 0;
        rear = -1;
    }

    public boolean isEmpty() {
        return rear < front;
    }

    public boolean isFull() {
        return rear == size - 1;
    }

    public void enqueue(String job) {
        if (isFull()) {
            System.out.println("Queue is full! Cannot add: " + job);
            return;
        }
        queue[++rear] = job;
        System.out.println("Enqueued: " + job);
        display();
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }
        System.out.println("Processing: " + queue[front++]);
        display();
    }

    public void peek() {
        if (!isEmpty())
            System.out.println("Next job: " + queue[front]);
        else
            System.out.println("Queue is empty!");
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue: []");
            return;
        }
        System.out.print("Queue: [ ");
        for (int i = front; i <= rear; i++)
            System.out.print(queue[i] + " ");
        System.out.println("]");
    }
}


public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpressionConverter converter = new ExpressionConverter();
        QueueArray printerQueue = new QueueArray(5);

        while (true) {
            System.out.println("\n========= MAIN MENU =========");
            System.out.println("1. Stack Operations");
            System.out.println("2. Queue Operations");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int mainChoice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (mainChoice) {
                case 1:
                    stackMenu(sc, converter);
                    break;
                case 2:
                    queueMenu(sc, printerQueue);
                    break;
                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }


    public static void stackMenu(Scanner sc, ExpressionConverter converter) {
        while (true) {
            System.out.println("\n----- STACK MENU -----");
            System.out.println("1. Push (simulate)");
            System.out.println("2. Pop (simulate)");
            System.out.println("3. Peek (simulate)");
            System.out.println("4. Check if Stack is Empty");
            System.out.println("5. Convert Infix to Postfix");
            System.out.println("6. Convert Infix to Prefix");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            Stack stack = new Stack(10); // temporary stack for simulation

            switch (choice) {
                case 1:
                    System.out.print("Enter a character to push: ");
                    char c = sc.next().charAt(0);
                    stack.push(c);
                    System.out.println("Pushed: " + c);
                    break;
                case 2:
                    char popped = stack.pop();
                    if (popped != '\0') System.out.println("Popped: " + popped);
                    break;
                case 3:
                    char top = stack.peek();
                    if (top != '\0') System.out.println("Top element: " + top);
                    break;
                case 4:
                    System.out.println("Stack is empty: " + stack.isEmpty());
                    break;
                case 5:
                    System.out.print("Enter infix expression: ");
                    String infix1 = sc.nextLine();
                    System.out.println("Postfix: " + converter.infixToPostfix(infix1));
                    break;
                case 6:
                    System.out.print("Enter infix expression: ");
                    String infix2 = sc.nextLine();
                    System.out.println("Prefix: " + converter.infixToPrefix(infix2));
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

   
    public static void queueMenu(Scanner sc, QueueArray printerQueue) {
        while (true) {
            System.out.println("\n----- QUEUE MENU -----");
            System.out.println("1. Enqueue (Add Print Job)");
            System.out.println("2. Dequeue (Process Job)");
            System.out.println("3. Peek (Next Job)");
            System.out.println("4. Check if Queue is Empty");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter document name: ");
                    String job = sc.nextLine();
                    printerQueue.enqueue(job);
                    break;
                case 2:
                    printerQueue.dequeue();
                    break;
                case 3:
                    printerQueue.peek();
                    break;
                case 4:
                    System.out.println("Queue is empty: " + printerQueue.isEmpty());
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
