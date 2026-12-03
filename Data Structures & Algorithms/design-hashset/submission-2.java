class MyHashSet {

    int capacity = 997;
        LinkedList<Integer>[] hashSet;

        public MyHashSet() {
            hashSet = new LinkedList[capacity];
        }

        public void add(int key) {
            int hash = key % capacity;
            if (hashSet[hash] == null) {
                LinkedList<Integer> list = new LinkedList<>();
                list.add(key);
                hashSet[hash] = list;
            } else if (!hashSet[hash].contains((Integer) key))
                hashSet[hash].add(key);
        }

        public void remove(int key) {
            int hash = key % capacity;
            if (hashSet[hash] != null)
                hashSet[hash].remove((Integer) key);
        }

        public boolean contains(int key) {
            int hash = key % capacity;
            if(hashSet[hash] == null)
                return false;
            return hashSet[hash].contains((Integer) key);
        }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */