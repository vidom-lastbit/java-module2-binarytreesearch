public class BST<E extends Comparable<E>> {

    protected static class Node<E> {
        protected E element;
        protected Node<E> left;
        protected Node<E> right;

        public Node(E e) {
            element = e;
        }
    }

    protected Node<E> root;
    protected int size = 0;

    public BST() {
    }

    public BST(E[] objects) {
        for (int i = 0; i < objects.length; i++) {
            insert(objects[i]);
        }
    }

    public boolean insert(E e) {
        if (root == null) {
            root = new Node<>(e);
        } else {
            Node<E> parent = null;
            Node<E> current = root;
            while (current != null) {
                if (e.compareTo(current.element) < 0) {
                    parent = current;
                    current = current.left;
                } else if (e.compareTo(current.element) > 0) {
                    parent = current;
                    current = current.right;
                } else {
                    return false; 
                }
            }
            if (e.compareTo(parent.element) < 0) {
                parent.left = new Node<>(e);
            } else {
                parent.right = new Node<>(e);
            }
        }
        size++;
        return true;
    }

    public boolean delete(E e) {
        Node<E> parent = null;
        Node<E> current = root;

        while (current != null) {
            if (e.compareTo(current.element) < 0) {
                parent = current;
                current = current.left;
            } else if (e.compareTo(current.element) > 0) {
                parent = current;
                current = current.right;
            } else {
                break; 
            }
        }

        if (current == null) {
            return false;
        }

        if (current.left == null) {
            if (parent == null) {
                root = current.right;
            } else {
                if (e.compareTo(parent.element) < 0) {
                    parent.left = current.right;
                } else {
                    parent.right = current.right;
                }
            }
        } else {
            Node<E> parentOfRightMost = current;
            Node<E> rightMost = current.left;

            while (rightMost.right != null) {
                parentOfRightMost = rightMost;
                rightMost = rightMost.right;
            }

            current.element = rightMost.element;

            if (parentOfRightMost.right == rightMost) {
                parentOfRightMost.right = rightMost.left;
            } else {
                parentOfRightMost.left = rightMost.left;
            }
        }

        size--;
        return true;
    }

    public int getSize() {
        return size;
    }

    public void inorder() {
        inorder(root);
        System.out.println(); 
    }

    protected void inorder(Node<E> root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.element + " ");
        inorder(root.right);
    }

    public void postorder() {
        postorder(root);
        System.out.println();
    }

    protected void postorder(Node<E> root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.element + " ");
    }

    public void preorder() {
        preorder(root);
        System.out.println();
    }

    protected void preorder(Node<E> root) {
        if (root == null) {
            return;
        }
        System.out.print(root.element + " ");
        preorder(root.left);
        preorder(root.right);
    }
}