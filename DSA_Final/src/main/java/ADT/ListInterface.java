/**
 *
 * @author Lee Xiao Syuen
 */
package ADT;

import java.util.Comparator;
import java.util.Iterator;

public interface ListInterface<T> extends Iterable<T> {
    
    void add(T item); // Add an item to the list
    
    boolean remove(T item); // Remove an item from the list
    
    T search(T item); // Search for an item in the list
    
    void update(T oldItem, T newItem); // Update an existing item
    
    void listAll(); // List all items
    
    boolean isEmpty(); // Check if the list is empty
    
    int size(); // Get the size of the list
    
    T get(int index); // Get an item by its index

    void sort(Comparator<T> comparator); // Sort the list with a comparator
    
    @Override
    Iterator<T> iterator(); // Allow iteration through the list
}
