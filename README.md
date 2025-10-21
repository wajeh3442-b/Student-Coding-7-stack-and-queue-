🧮 Stack and Queue Operations Project (Java)
📘 Overview

This project demonstrates Stack-based expression conversion and Queue operations using Java.
It includes:

Manual implementation of Stack and Queue (no built-in collections)

Infix to Postfix and Infix to Prefix conversions using the Shunting Yard Algorithm

Printer Queue Simulation using FIFO (First-In-First-Out) logic

Interactive Menu System for user-friendly testing

📂 Project Structure
StackQueueMenus.java      # Main Java program (menu-based)

🧠 Features
🧩 Part A: Stack-Based Expression Conversion
Task 1 – Stack Implementation

Implements a stack with the following operations:

push() — Insert element onto the stack

pop() — Remove and return the top element

peek() — View the top element without removing it

isEmpty() — Check if the stack is empty

Task 2 – Infix to Postfix Conversion

Converts an infix expression (e.g., A + B * C) to postfix using the Shunting Yard Algorithm.
Example:
Input: (A + B) * (C - D)
Output: A B + C D - *

Task 3 – Infix to Prefix Conversion

Converts an infix expression to prefix using these steps:

Reverse the infix expression

Swap parentheses

Convert to postfix

Reverse the postfix result to get prefix

Example:
Input: (A + B) * (C - D)
Output: * + A B - C D

🖨️ Part B: Queue Operations
Task 4 – Queue Implementation

Implements a queue with:

enqueue() — Add job to the queue

dequeue() — Remove job from the front

peek() — View the next job without removing it

isEmpty() — Check if queue is empty

Task 5 – Printer Queue Simulation

Simulates a printer queue that processes print jobs in FIFO order.

Example:

Enqueue: "Document1"
Enqueue: "Document2"
Dequeue → Processing: "Document1"
Queue: ["Document2"]

🧭 Menu System

When you run the program, you’ll see the following menus:

Main Menu
========= MAIN MENU =========
1. Stack Operations
2. Queue Operations
3. Exit

Stack Menu
----- STACK MENU -----
1. Push (simulate)
2. Pop (simulate)
3. Peek (simulate)
4. Check if Stack is Empty
5. Convert Infix to Postfix
6. Convert Infix to Prefix
7. Back to Main Menu

Queue Menu
----- QUEUE MENU -----
1. Enqueue (Add Print Job)
2. Dequeue (Process Job)
3. Peek (Next Job)
4. Check if Queue is Empty
5. Back to Main Menu

⚙️ How to Run

Open the project in IntelliJ, NetBeans, Eclipse, or any Java IDE.

Copy the code into a file named StackQueueMenus.java.

Compile and run:

javac StackQueueMenus.java
java StackQueueMenus


Follow the on-screen menu instructions.

🧾 Sample Output
========= MAIN MENU =========
1. Stack Operations
2. Queue Operations
3. Exit
Enter your choice: 1

----- STACK MENU -----
Enter your choice: 5
Enter infix expression: (A + B) * (C - D)
Postfix: AB+CD-*

Enter your choice: 6
Enter infix expression: (A + B) * (C - D)
Prefix: *+AB-CD

========= MAIN MENU =========
Enter your choice: 2
----- QUEUE MENU -----
Enter your choice: 1
Enter document name: Document1
Enqueued: Document1
Queue: [ Document1 ]

Enter your choice: 2
Processing: Document1
Queue: []

👨‍💻 Technologies Used

Language: Java (JDK 8+)

Concepts: Stack, Queue, Algorithmic Expression Conversion

Data Structures: Arrays

🏁 Learning Outcomes

Understanding of Stack and Queue fundamentals

Application of Infix-Postfix-Prefix conversion logic

Implementation of manual data structures without built-in Java collections

Development of a menu-driven console application
