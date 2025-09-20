package ADT;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/*
 *
 *@author NelsonTay
 * 
 */

import java.util.Iterator;

public interface PriorityQueueADT<T> {
    void enqueue(T item);       // Add an item to the priority queue
    T dequeue();                // Remove and return the highest priority item
    T peek();                   // Return the highest priority item without removing it
    boolean isEmpty();          // Check if the queue is empty
    int size();                 // Return the number of items in the queue
    
    boolean remove(T item);     // Remove a specific item from the queue
    T find(T item);             // Find a specific item in the queue
    boolean contains(T item);   // Check if a specific item exists in the queue
    void clear();               // Clear all items from the queue
    T[] toArray();              // Return the queue elements as an array
    Iterator<T> iterator();     // Return an iterator over the queue elements
}



