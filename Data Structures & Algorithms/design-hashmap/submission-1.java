class MyHashMap {

    private int capacity = 997;

    private class HashMapNode {
        int key;
        int value;

        HashMapNode(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    LinkedList<HashMapNode>[] hashMap;

    public MyHashMap() {
        hashMap = new LinkedList[capacity];
    }

    public void put(int key, int value) {
        int hash = key % capacity;
        HashMapNode node = new HashMapNode(key, value);
        if (hashMap[hash] == null) {
            hashMap[hash] = new LinkedList<>();
            hashMap[hash].add(node);
        } else {
            HashMapNode existing = search(hashMap[hash], key);
            if (existing == null)
                hashMap[hash].add(node);
            else
                existing.value = value;
        }
    }

    public int get(int key) {
        int hash = key % capacity;
        HashMapNode node = search(hashMap[hash], key);
        if (node == null)
            return -1;
        return node.value;
    }

    public void remove(int key) {
        int hash = key % capacity;
        HashMapNode node = search(hashMap[hash], key);
        if (node != null)
            hashMap[hash].remove(node);

    }

    private HashMapNode search(LinkedList<HashMapNode> mapEntry, int key) {
        if (mapEntry != null) {
            for (HashMapNode node : mapEntry)
                if (node.key == key)
                    return node;
        }
        return null;
    }
}
    