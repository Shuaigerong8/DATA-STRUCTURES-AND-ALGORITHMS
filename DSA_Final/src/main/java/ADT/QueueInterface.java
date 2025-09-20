// Author: Xiao Yuan
package ADT;

import java.util.Iterator;

public interface QueueInterface<T> {

    public Iterator<T> getIterator();
    public void enqueue(T item);
    public T dequeue();
    public T getFront();
    public boolean isEmpty();
    public void clear();
    public T search(T item);
    public boolean update(T oldItem, T newItem);
    public T getElementAt(int index);
    public int size();

    
    public int getFrontIndex();
    public int getCapacity();
    public T[] getQueue();
    public int getBackIndex();
}
