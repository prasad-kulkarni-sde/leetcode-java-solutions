package Hashmap;

import java.util.LinkedHashMap;
import java.util.Map;
/*Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.

Implement the LRUCache class:

LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
int get(int key) Return the value of the key if the key exists, otherwise return -1.
void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least recently used key.
The functions get and put must each run in O(1) average time complexity.

omo : ) */

class LRUCache {
    Map<Integer,Integer> LRUCache;
    private final int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        LRUCache= new LinkedHashMap<>(capacity,1f,true);

    }

    public int get(int key) {
        if(LRUCache.get(key)==null){
            return -1;
        }
        return LRUCache.get(key);

    }

    public void put(int key, int value) {
        LRUCache.put(key,value);
        if(LRUCache.size()>capacity){
            for(var i: LRUCache.entrySet()){
                LRUCache.remove(i.getKey());
                break;
            }
        }
    }
}


/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
public class Hashmap_Med_146_LRU_Cache {
    public static void main(String[] args) {

    }
}
