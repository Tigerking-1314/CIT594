public class MyHashTable<T extends Comparable<T>> {
    private MyTree[] body;
    private int capacity;
    private int size;

    public MyHashTable() {
        this.capacity = 701;
        this.body = (MyTree<T>[])new MyTree[capacity];
        this.size = 0;
    }
    public MyHashTable(int capacity) {
        if (capacity <= 0){
            throw new IllegalArgumentException("capacity need to be > 0");
        }
        this.capacity = capacity;
        this.body = (MyTree<T>[])new MyTree[capacity];
        this.size = 0;
    }
    private int index(T item){
        return Math.floorMod(item.hashCode(), capacity);
    }

    public MyNode add(T item){
        if (item == null) {
            throw new IllegalArgumentException("item can't be null");
        }
        int index = index(item);
        if (body[index] == null){
            body[index] = new MyTree<>();
        }
        int oldTree = body[index].getSize();
        MyNode<T> result = body[index].insert(item);
        int newTree = body[index].getSize();
        if (newTree > oldTree){
            this.size++;
        }

        return result;
    }
    public MyNode contains(T item){
        if (item == null){
            throw new IllegalArgumentException("item can't be null");
        }
        int index = index(item);
        if (body[index] == null){
            return null;
        }
        return body[index].contains(item);
    }

    public boolean remove(T item){
        if (item == null){
            throw new IllegalArgumentException("item can't be null");
        }
        int index = index(item);
        if (body[index] == null){
            return false;
        }
        boolean success = body[index].remove(item);
        if (success){
            this.size--;
        }
        return success;
    }
    public boolean isEmpty(){
        return this.size == 0;
    }
    public int size(){
        return this.size;
    }
    public void clear(){
        for (int i = 0; i < this.capacity; i++){
            this.body[i] = null;
        }
        this.size = 0;
    }
    public static void main(String[] args) {
        MyHashTable<String> table = new MyHashTable<>();
        System.out.println("Insert Bob: " + table.add("Bob"));
        System.out.println("Insert Alice: " + table.add("Alice"));
        System.out.println("Insert Anne: " + table.add("Anne"));
        System.out.println("Insert Ruby: " + table.add("Ruby"));
        System.out.println("Insert John: " + table.add("John"));
        System.out.println("Total size: " + table.size());
        System.out.println("Contains Alice: " + table.contains("Alice"));
        System.out.println("Contains Tiger: " + table.contains("Tiger"));
        System.out.println("Insert duplicate Bob: " + table.add("Bob"));
        System.out.println("Remove Anne: " + table.remove("Anne"));
        System.out.println("Remove Anne again: " + table.remove("Anne"));
    }
}
