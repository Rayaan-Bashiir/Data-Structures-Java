package Chapter_5;

import java.util.Scanner;

public class CircularQueue {
    int[] arr;
    int front = 0;
    int rear = -1;
    int size = 0;
    int capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == capacity;
    }

    boolean exists(int value) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            if (arr[index] == value) {
                return true;
            }
        }
        return false;
    }

    void enqueue(int value) {
        if (isFull()) {
            System.out.println("Error: Queue is full!");
            return;
        }
        if (exists(value)) {
            System.out.println("Error: Duplicate value is not allowed!");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = value;
        size++;
        System.out.println("Inserted: " + value);
    }

    void dequeue() {
        if (isEmpty()) {
            System.out.println("Error: Queue is empty!");
            return;
        }
        System.out.println("Removed: " + arr[front]);
        front = (front + 1) % capacity;
        size--;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("Queue elements: ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(arr[index] + " ");
        }
        System.out.println();
    }

    void search(int value) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            if (arr[index] == value) {
                System.out.println("Found " + value + " at position " + i);
                return;
            }
        }
        System.out.println("Element not found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter queue capacity: ");
        int cap = sc.nextInt();

        CircularQueue q = new CircularQueue(cap);
        int choice;

        do {
            System.out.println("\n1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Display");
            System.out.println("4. Search");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter value: ");
                q.enqueue(sc.nextInt());
            } else if (choice == 2) {
                q.dequeue();
            } else if (choice == 3) {
                q.display();
            } else if (choice == 4) {
                System.out.print("Enter value to search: ");
                q.search(sc.nextInt());
            }
        } while (choice != 0);

        sc.close();
    }
}