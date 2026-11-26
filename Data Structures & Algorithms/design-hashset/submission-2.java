class MyHashSet {
  List[] buckets;

  public MyHashSet() {
    this.buckets = new ArrayList[10];
  }

  public void add(int key) {
    int index = key % this.buckets.length;

    if (buckets[index] == null) {
      this.buckets[index] = new ArrayList<Integer>();
    }

    if (!contains(key)) {
      this.buckets[index].add(key);
    }
  }

  public void remove(int key) {
    int index = key % this.buckets.length;

    if (contains(key)) {
      this.buckets[index].remove(Integer.valueOf(key));
    }
  }

  public boolean contains(int key) {
    int index = key % this.buckets.length;

    return this.buckets[index] != null && this.buckets[index].contains(Integer.valueOf(key));
  }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */