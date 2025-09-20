package ADT;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
 *
 *@author NelsonTay
 * 
 */

import Entity.Event;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class EventPriorityQueue implements PriorityQueueADT<Event>, Iterable<Event> {
    private Event[] queue;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public EventPriorityQueue() {
        queue = new Event[DEFAULT_CAPACITY];
        size = 0;
    }

    @Override
    public void enqueue(Event item) {
        if (size == queue.length) {
            expandCapacity();
        }
        queue[size] = item;
        size++;
        sortQueue();  // Sort after adding the new item
    }

    @Override
    public Event dequeue() {
        if (isEmpty()) {
            return null;
        }
        Event highestPriorityEvent = queue[0];
        // Shift elements to the left
        for (int i = 1; i < size; i++) {
            queue[i - 1] = queue[i];
        }
        size--;
        queue[size] = null;  // Clear the last element
        return highestPriorityEvent;
    }

    @Override
    public Event peek() {
        if (isEmpty()) {
            return null;
        }
        return queue[0];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean remove(Event item) {
        for (int i = 0; i < size; i++) {
            if (queue[i].equals(item)) {
                // Shift elements to the left
                for (int j = i; j < size - 1; j++) {
                    queue[j] = queue[j + 1];
                }
                size--;
                queue[size] = null;  // Clear the last element
                return true;
            }
        }
        return false;  // Item not found
    }

    @Override
    public Event find(Event item) {
        for (int i = 0; i < size; i++) {
            if (queue[i].equals(item)) {
                return queue[i];
            }
        }
        return null;  // Item not found
    }

    @Override
    public boolean contains(Event item) {
        return find(item) != null;
    }

    @Override
    public void clear() {
        queue = new Event[DEFAULT_CAPACITY];
        size = 0;
    }

    @Override
    public Event[] toArray() {
        Event[] array = new Event[size];
        for (int i = 0; i < size; i++) {
            array[i] = queue[i];
        }
        return array;
    }

    @Override
    public Iterator<Event> iterator() {
        return new EventPriorityQueueIterator();
    }

    // Inner class to implement the Iterator for EventPriorityQueue
    private class EventPriorityQueueIterator implements Iterator<Event> {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        @Override
        public Event next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return queue[currentIndex++];
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Remove not supported by this iterator.");
        }
    }

    // Helper method to expand capacity when the queue is full
    private void expandCapacity() {
        Event[] newQueue = new Event[queue.length * 2];
        for (int i = 0; i < size; i++) {
            newQueue[i] = queue[i];
        }
        queue = newQueue;
    }

    // Helper method to sort the queue based on priority
    private void sortQueue() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1 - i; j++) {
                if (queue[j].getPriority() < queue[j + 1].getPriority()) {
                    // Swap the elements
                    Event temp = queue[j];
                    queue[j] = queue[j + 1];
                    queue[j + 1] = temp;
                }
            }
        }
    }

    // Optional: Debug method to print all events
    public void printAllEvents() {
        for (int i = 0; i < size; i++) {
            System.out.println(queue[i]);
        }
    }
}
