/**
 *
 * @author Lee Xiao Syuen
 */
package ADT;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedList<T> implements ListInterface<T> {

    private Node<T> head;
    private int size;

    // Node class
    private static class Node<T> {

        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    @Override
    public void add(T element) {
        Node<T> newNode = new Node<>(element);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++; 
    }
    
    public T get(int index) {
    if (index < 0 || index >= size) {
        throw new IndexOutOfBoundsException("Invalid index: " + index);
    }
    Node<T> current = head;
    for (int i = 0; i < index; i++) {
        current = current.next;
    }
    return current.data;
}

    @Override
    public boolean remove(T item) {
        if (head == null) {
            return false;
        }
        if (head.data.equals(item)) {
            head = head.next;
            return true;
        }
        Node<T> current = head;
        while (current.next != null && !current.next.data.equals(item)) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
            return true;
        }
        return false;
    }

    @Override
    public T search(T item) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(item)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    @Override
    public void update(T oldItem, T newItem) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(oldItem)) {
                current.data = newItem;
                return;
            }
            current = current.next;
        }
    }

    @Override
    public void listAll() {
        Node<T> current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public int size() {
        return size;  // Return the size of the list
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T data = current.data;
                current = current.next;
                return data;
            }
        };

    }
    
    public void sort(java.util.Comparator<T> comparator) {
    if (size > 1) {
        boolean wasChanged;

        do {
            Node<T> current = head;
            Node<T> previous = null;
            Node<T> next = head.next;
            wasChanged = false;

            while (next != null) {
                if (comparator.compare(current.data, next.data) > 0) {
                    wasChanged = true;

                    if (previous != null) {
                        Node<T> sig = next.next;

                        previous.next = next;
                        next.next = current;
                        current.next = sig;
                    } else {
                        Node<T> sig = next.next;

                        head = next;
                        next.next = current;
                        current.next = sig;
                    }

                    previous = next;
                    next = current.next;
                } else {
                    previous = current;
                    current = next;
                    next = next.next;
                }
            }
        } while (wasChanged);
    }
}


}
