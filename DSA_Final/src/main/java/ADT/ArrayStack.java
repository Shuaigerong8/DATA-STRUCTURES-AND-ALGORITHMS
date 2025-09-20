/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ADT;

import ADT.StackInterface;
import java.util.NoSuchElementException;
/**
 *
 * @author USER
 */
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayStack<T> implements StackInterface<T>, Iterable<T> {

    private T[] array;
    private int topIndex; // index of top entry
    private static final int DEFAULT_CAPACITY = 50;

    public int getTopIndex() {
        return topIndex;
    }

    
    
    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }

    public ArrayStack(int initialCapacity) {
        array = (T[]) new Object[initialCapacity];
        topIndex = -1;
    }

    @Override
    public void push(T newEntry) {
        if (topIndex + 1 >= array.length) {
            // Expand the array if necessary
            expandCapacity();
        }
        array[++topIndex] = newEntry;
    }

    @Override
    public T peek() {
        if (!isEmpty()) {
            return array[topIndex];
        }
        return null;
    }

    @Override
    public T pop() {
        if (!isEmpty()) {
            T top = array[topIndex];
            array[topIndex--] = null; // Remove reference to allow garbage collection
            return top;
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return topIndex < 0;
    }

    public void clear() {
        while (!isEmpty()) {
            pop();
        }
    }

     public void listAll() {
        if (!isEmpty()) {
            System.out.println("Stack contents:");
                System.out.printf("%-15s %-25s %-20s %-10s %n",
                "Donee ID", "Name", "Phone No", "Donation");
        System.out.println("--------------  ------------------------  -------------------  ---------");
            for (int i = 0; i <= topIndex; i++) {
                System.out.println(array[i]);
            }
        } else {
            System.out.println("Stack is empty.");
        }
    }

    private void expandCapacity() {
        int newCapacity = 2 * array.length;
        array = java.util.Arrays.copyOf(array, newCapacity);
    }

    
    public T peek(int i) {
        if (i < 0 || i > topIndex) {
            throw new IndexOutOfBoundsException("Index " + i + " is out of bounds.");
        }
        return array[topIndex - i];
    }
    
    @Override
public Iterator<T> iterator() {
        return new iterator();
    }

    private class iterator implements Iterator<T> {
        private int currentIndex = topIndex;

        @Override
        public boolean hasNext() {
            return currentIndex >= 0;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return array[currentIndex--];
        }
    }
}