class MyHashSet {
    List<Integer> myList;

    public MyHashSet() {
        this.myList = new ArrayList<>();
    }
    
    public void add(int key) {
        if (!this.myList.contains(key)) {
            this.myList.add(key);
        }
    }
    
    public void remove(int key) {
        this.myList.remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        return this.myList.contains(key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */