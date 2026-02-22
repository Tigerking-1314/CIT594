public class MyTree<T extends Comparable<T>> {
    private MyNode<T> root;
    private int size;

    public MyTree() {
        this.root = null;
        this.size = 0;
    }
    public int getSize() {
        return this.size;
    }
    public MyNode<T> getRoot() {
        return root;
    }

    public MyNode insert(T item) {
        if (item == null) {
            throw new IllegalArgumentException("item can't be null");
        }
        if (this.root == null) {
            this.root = new MyNode<>(item);
            this.size++;
            return this.root;
        }
        MyNode<T> current = this.root;
        MyNode<T> parent = null;
        while(current != null) {
            parent = current;
            if (item.equals(parent.getItem())) {
                return current;
            }
            int compare = item.compareTo(current.getItem());
            if (compare < 0){
                current = current.getLeft();
            }else{
                current = current.getRight();
            }
        }
        MyNode<T> newNode = new MyNode<>(item);
        newNode.setParent(parent);
        if(item.compareTo(parent.getItem()) < 0){
            parent.setLeft(newNode);
        }else{
            parent.setRight(newNode);
        }
        this.size++;
        return newNode;
    }
    //Contains
    public MyNode contains(T item) {
        if (item == null) {
            throw new IllegalArgumentException("item can't be null");
        }
        MyNode<T> current = this.root;
        while (current != null) {
            if (item.equals(current.getItem())) {
                return current;
            }
            int compare = item.compareTo(current.getItem());
            if(compare < 0){
                current = current.getLeft();
            }else{
                current = current.getRight();
            }
        }
        return null;
    }

    //remove
    public boolean remove(T item) {
        if (item == null) {
            throw new IllegalArgumentException("item can't be null");
        }
        MyNode<T> current = this.root;
        while (current != null) {
            if (item.equals(current.getItem())) {
                removeNode(current);
                this.size--;
                return true;
            }
            int compare = item.compareTo(current.getItem());
            if (compare < 0) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }
        return false;
    }

    private void removeNode(MyNode<T> node) {
        MyNode<T> parent = node.getParent();
        MyNode<T> left = node.getLeft();
        MyNode<T> right = node.getRight();
        if (left == null && right == null) {
            if (parent == null) {
                this.root = null;
            } else if (parent.getLeft() == node) {
                parent.setLeft(null);
            } else {
                parent.setRight(null);
            }
            return;
        }
        //one child
        if (left == null || right == null) {
            MyNode<T> child;
            if (left != null) {
                child = left;
            } else {
                child = right;
            }
            if (parent == null) {
                root = child;
                child.setParent(null);
            } else if (parent.getLeft() == node) {
                parent.setLeft(child);
                child.setParent(parent);
            } else {
                parent.setRight(child);
                child.setParent(parent);
            }
            return;
        }
        //Two child
        MyNode<T> successor = getMin(right);//Find right node smallest one
        MyNode<T> succParent = successor.getParent();
        MyNode<T> succRight = successor.getRight();

        if (successor != right) {
            if (succParent.getLeft() == successor) {
                succParent.setLeft(succRight);
            } else {
                succParent.setRight(succRight);
            }
            if (succRight != null) {
                succRight.setParent(succParent);
            }
            successor.setRight(right);
            right.setParent(successor);
        }
        successor.setLeft(left);
        left.setParent(successor);

        if (parent == null){
            root = successor;
            successor.setParent(null);
        }else if (parent.getLeft() == node){
            parent.setLeft(successor);
            successor.setParent(parent);
        }else{
            parent.setRight(successor);
            successor.setParent(parent);
        }
        return;
    }
    private MyNode<T> getMin (MyNode<T> node){
        while (node.getLeft() != null){
            node = node.getLeft();
        }
        return node;
    }
    public String toString(){
       StringBuilder sb = new StringBuilder();
        order_T(root, sb);
        return sb.toString();
    }
    private void order_T(MyNode<T> node, StringBuilder sb){
        if (node == null){
            return;
        }
        order_T(node.getLeft(), sb);
        if (sb.length() > 0){
            sb.append(", ");
        }
        sb.append(node.getItem());
        order_T(node.getRight(), sb);
    }
}

