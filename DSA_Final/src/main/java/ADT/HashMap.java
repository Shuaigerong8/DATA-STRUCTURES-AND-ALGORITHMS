/**
 *
 * @author Lee Xiao Syuen
 */
package ADT;

import java.util.*;
import java.util.function.BiConsumer;

public class HashMap<K, V> implements DictionaryInterface<K, V> {

    private static final int INITIAL_CAPACITY = 16; // Default capacity
    private static final float LOAD_FACTOR = 0.75f;

    private Node<K, V>[] buckets;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public HashMap() {
        this.capacity = INITIAL_CAPACITY;
        this.buckets = (Node<K, V>[]) new Node[capacity]; // Suppress warning for generic array creation
        this.size = 0;
    }

    private static class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    @Override
    public void put(K key, V value) {
        int bucketIndex = hash(key);
        Node<K, V> newNode = new Node<>(key, value);

        Node<K, V> current = buckets[bucketIndex];
        if (current == null) {
            buckets[bucketIndex] = newNode;
        } else {
            Node<K, V> previous = null;
            while (current != null) {
                if (current.key.equals(key)) {
                    current.value = value;
                    return;
                }
                previous = current;
                current = current.next;
            }
            previous.next = newNode;
        }
        size++;

        if (size >= capacity * LOAD_FACTOR) {
            resize();
        }
    }

    @Override
    public V get(K key) {
        int bucketIndex = hash(key);
        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    @Override
    public V remove(K key) {
        int bucketIndex = hash(key);
        Node<K, V> current = buckets[bucketIndex];
        Node<K, V> previous = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    buckets[bucketIndex] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    private void resize() {
        capacity *= 2;
        Node<K, V>[] newBuckets = (Node<K, V>[]) new Node[capacity];
        Node<K, V>[] oldBuckets = buckets;

        buckets = newBuckets;
        size = 0;

        for (Node<K, V> node : oldBuckets) {
            while (node != null) {
                put(node.key, node.value);
                node = node.next;
            }
        }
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
    public boolean containsKey(K key) {
        int bucketIndex = hash(key);
        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {
            if (current.key.equals(key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void clear() {
        buckets = (Node<K, V>[]) new Node[capacity];
        size = 0;
    }

    public Set<K> keySet() {
        Set<K> keySet = new HashSet<>();
        for (Node<K, V> node : buckets) {
            while (node != null) {
                keySet.add(node.key);
                node = node.next;
            }
        }
        return keySet;
    }

    public Collection<V> values() {
        Collection<V> values = new ArrayList<>();
        for (Node<K, V> node : buckets) {
            while (node != null) {
                values.add(node.value);
                node = node.next;
            }
        }
        return values;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> entrySet = new HashSet<>();
        for (Node<K, V> node : buckets) {
            while (node != null) {
                entrySet.add(new AbstractMap.SimpleEntry<>(node.key, node.value));
                node = node.next;
            }
        }
        return entrySet;
    }

    public V getOrDefault(K key, V defaultValue) {
        V value = get(key);
        return (value != null) ? value : defaultValue;
    }

    public void forEach(BiConsumer<K, V> action) {
        for (Node<K, V> bucket : buckets) {
            Node<K, V> current = bucket;
            while (current != null) {
                action.accept(current.key, current.value);
                current = current.next;
            }
        }
    }
}
