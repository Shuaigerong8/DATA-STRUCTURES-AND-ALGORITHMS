/**
 *
 * @author Lee Xiao Syuen
 */
package ADT;

import java.util.function.BiConsumer;

public interface DictionaryInterface<K, V> {
    void put(K key, V value);
    V get(K key);
    V remove(K key);
    boolean containsKey(K key);
    int size();
    boolean isEmpty();
    V getOrDefault(K key, V defaultValue);
    void forEach(BiConsumer<K, V> action);
}
