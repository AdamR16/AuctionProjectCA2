// Maps an int ID to an object. Collisions are handled by chaining.
package org.example;

import java.io.Serializable;

public class HashTable<V> implements Serializable {

    private static class Entry<V> implements Serializable {
        private final int key;
        private V value;
        private Entry<V> next;

        Entry(int key, V value, Entry<V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final Entry<V>[] table;

    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {
        table = (Entry<V>[]) new Entry[capacity];
    }

    // Turns a key into a valid array position
    private int hash(int key) {
        return Math.floorMod(key * 31 + 9, table.length);
    }

    // Adds a new entry, or replaces the value if the key already exists
    public void put(int key, V value) {
        int index = hash(key);

        for (Entry<V> e = table[index]; e != null; e = e.next) {
            if (e.key == key) {
                e.value = value;
                return;
            }
        }

        table[index] = new Entry<>(key, value, table[index]);
    }

    // Returns the value for this key, or null if it isn't there
    public V get(int key) {
        for (Entry<V> e = table[hash(key)]; e != null; e = e.next) {
            if (e.key == key) {
                return e.value;
            }
        }
        return null;
    }

    // Removes the entry for a key, if there is one
    public void remove(int key) {
        int index = hash(key);
        Entry<V> previous = null;

        for (Entry<V> e = table[index]; e != null; e = e.next) {
            if (e.key == key) {
                if (previous == null) {
                    table[index] = e.next;
                } else {
                    previous.next = e.next;
                }
                return;
            }
            previous = e;
        }
    }
}
