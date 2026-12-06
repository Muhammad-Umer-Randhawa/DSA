package BinarySearchTree.Classwork;
public class AVLTree {
    private int key, height;
    private AVLTree left, right;

    public static final AVLTree NIL = new AVLTree();

    public AVLTree(int key) {
        this.key = key;
        left = right = NIL;
    }

    public boolean add(int key) {
        int oldSize = size();
        grow(key);
        return size() > oldSize;
    }

    public AVLTree grow(int key) {
        if (this == NIL) return new AVLTree(key);
        if (key == this.key) return this; // prevent key duplication
        if (key < this.key) left = left.grow(key);
        else right = right.grow(key);
        rebalance();
        height = 1 + Math.max(left.height, right.height);
        return this;
    }

    public int size() {
        if (this == NIL) return 0;
        return 1 + left.size() + right.size();
    }

    public String toString() {
        if (this == NIL) return "";
        return left.toString() + " " + key + " " + right.toString();
    }

    private AVLTree() { // constructs the empty tree
        left = right = this;
        height = -1;
    }

    private AVLTree(int key, AVLTree left, AVLTree right) {
        this.key = key;
        this.left = left;
        this.right = right;
        height = 1 + Math.max(left.height, right.height);
    }

    private void rebalance() {
        if (right.height > left.height + 1) {
            if (right.left.height > right.right.height) right.rotateRight();
            rotateLeft();
        }
        else if (left.height > right.height + 1) {
            if (left.right.height > left.left.height) left.rotateLeft();
            rotateRight();
        }
    }

    private void rotateLeft() {
        left = new AVLTree(key, left, right.left);
        key = right.key;
        right = right.right;
    }

    private void rotateRight() {
        right = new AVLTree(key, left.right, right);
        key = left.key;
        left = left.left;
    }
    public String preOrder() {
        if (this == NIL) return "";
        return key + " " + left.preOrder() + right.preOrder();
    }

    public static void main(String[] args) {
        AVLTree ll = new AVLTree(30); ll.add(20); ll.add(10);
        System.out.println("LL: " + ll.preOrder().trim());   // 20 10 30

        AVLTree rr = new AVLTree(10); rr.add(20); rr.add(30);
        System.out.println("RR: " + rr.preOrder().trim());   // 20 10 30

        AVLTree lr = new AVLTree(30); lr.add(10); lr.add(20);
        System.out.println("LR: " + lr.preOrder().trim());   // 20 10 30

        AVLTree rl = new AVLTree(10); rl.add(30); rl.add(20);
        System.out.println("RL: " + rl.preOrder().trim());   // 20 10 30
    }
}
