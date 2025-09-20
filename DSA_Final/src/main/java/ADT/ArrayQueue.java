package ADT;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayQueue<T> implements QueueInterface<T> {

    private T[] queue; // Array to hold the queue elements
    private int frontIndex; // Index of the front of the queue
    private int backIndex; // Index of the back of the queue
    private int capacity; // Capacity of the array
    private int size; // Current size of the queue

    // Default constructor with a default capacity
    public ArrayQueue() {
        this(1000); // Default capacity is 1000
    }

    // Constructor with specified capacity
    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        this.queue = (T[]) new Object[capacity];
        this.frontIndex = 0;
        this.backIndex = -1;
        this.size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == capacity) {
            System.out.println("Queue is full. Cannot enqueue item: " + item);
            return;
        }
        backIndex = (backIndex + 1) % capacity;
        queue[backIndex] = item;
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
           System.out.println("Queue is empty. Cannot dequeue.");
            return null;
        }
        T frontItem = queue[frontIndex];
        queue[frontIndex] = null; // Clear the slot for garbage collection
        frontIndex = (frontIndex + 1) % capacity; // Circular increment
        size--;
        return frontItem;
    }

    @Override
    public T getFront() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No front element.");
            return null;
        }
        return queue[frontIndex];
    }

    @Override
    public T getElementAt(int index) {
        return queue[index];
    }
    
    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        for (int i = 0; i < capacity; i++) {
            queue[i] = null;
        }
        frontIndex = 0;
        backIndex = -1;
        size = 0;
    }

    @Override
    public T search(T item) {
        for (int i = 0; i < size; i++) {
            int index = (frontIndex + i) % capacity;
            if (queue[index].equals(item)) {
                return queue[index];
            }
        }
        System.out.println("Item not found in queue.");
        return null;
    }

    @Override
    public boolean update(T oldItem, T newItem) {
        for (int i = 0; i < size; i++) {
            int index = (frontIndex + i) % capacity;
            if (queue[index].equals(oldItem)) {
                queue[index] = newItem;
                return true; // Indicate the update was successful
            }
        }
        System.out.println("Item not found in queue. Cannot update.");
        return false; // Indicate the update was not successful
    }

    @Override
    public Iterator<T> getIterator() {
        return new Iterator<T>() {
            private int currentIndex = frontIndex;
            private int numElementsReturned = 0;

            @Override
            public boolean hasNext() {
                return numElementsReturned < size;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No more elements in the queue.");
                }
                T item = queue[currentIndex];
                currentIndex = (currentIndex + 1) % capacity;
                numElementsReturned++;
                return item;
            }
        };
    }

    @Override
    public int getFrontIndex() {
        return frontIndex;
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public T[] getQueue() {
        return queue;
    }

    @Override
    public int getBackIndex() {
        return backIndex;
    }
}
