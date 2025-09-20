/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ADT;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayListCollection<T> implements CollectionADT<T>, Iterable<T> {
    private T[] collection;
    private int size;
    private static final int INITIAL_CAPACITY = 10;

    // Constructor
    @SuppressWarnings("unchecked")
    public ArrayListCollection() {
        collection = (T[]) new Object[INITIAL_CAPACITY];
        size = 0;
    }

    // Add an item to the collection, resize if necessary
    @Override
    public void add(T item) {
        if (size == collection.length) {
            resize();
        }
        collection[size++] = item;
    }

    // Remove an item by value, returns true if item was removed
    @Override
    public boolean remove(T item) {
        for (int i = 0; i < size; i++) {
            if (collection[i].equals(item)) {
                remove(i);
                return true;
            }
        }
        return false;
    }

    // Remove an item by index
    public T remove(int index) {
        if (index >= 0 && index < size) {
            T removedItem = collection[index];
            for (int i = index; i < size - 1; i++) {
                collection[i] = collection[i + 1];
            }
            collection[--size] = null;  // Prevent memory leak
            return removedItem;
        } else {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // Get an item by index
    @Override
    public T get(int index) {
        if (index >= 0 && index < size) {
            return collection[index];
        } else {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // Get the size of the collection
    @Override
    public int size() {
        return size;
    }

    // Check if the collection is empty
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    // Internal method to resize the array when it's full
    @SuppressWarnings("unchecked")
    private void resize() {
        T[] newCollection = (T[]) new Object[collection.length * 2];
        System.arraycopy(collection, 0, newCollection, 0, size);
        collection = newCollection;
    }

    // Iterator implementation
    @Override
    public Iterator<T> iterator() {
        return new ArrayListIterator();
    }

    // Iterator class
    private class ArrayListIterator implements Iterator<T> {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return collection[currentIndex++];
        }
    }
}

