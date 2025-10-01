package org.example;

import java.util.ArrayDeque;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        // Pila de enteros con ArrayDeque
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Pila (pop): " + stack.pop());

        // Cola de cadenas con LinkedList++
        LinkedList<String> queue = new LinkedList<>();
        queue.add("Primero");
        queue.add("Segundo");
        queue.add("Tercero");
        System.out.println("Cola (poll): " + queue.poll());

        // Cola circular de enteros con arreglo fijo
        CircularQueue circularQueue = new CircularQueue(5);
        circularQueue.enqueue(1);
        circularQueue.enqueue(2);
        circularQueue.enqueue(3);
        circularQueue.enqueue(4);
        circularQueue.enqueue(5);
        System.out.println("Cola circular (dequeue): " + circularQueue.dequeue());
        circularQueue.enqueue(6);
        while (!circularQueue.isEmpty()) {
            System.out.println("Cola circular (dequeue): " + circularQueue.dequeue());
        }
    }
}
