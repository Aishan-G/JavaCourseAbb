package Task10p1.model;


import java.util.HashMap;
import java.util.Map;

public class Cache<K, V> {

    private Map<K, V> store = new HashMap<>();

    public void put(K key, V value) {
        store.put(key, value);
    }

    public V get(K key) {
        return store.get(key);
    }

    public void delete(K key) {
        store.remove(key);
    }
}
