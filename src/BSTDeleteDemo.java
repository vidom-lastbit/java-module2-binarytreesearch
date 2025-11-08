public class BSTDeleteDemo {

    public static void main(String[] args) {
        
        System.out.println("--- Kiem thu Truong hop 2 (Hinh 25.13) ---");
        Integer[] data1 = {20, 10, 40, 16, 30, 80, 14, 27, 50};
        BST<Integer> tree1 = new BST<>(data1);

        System.out.print("Cay ban dau (a) (duyet preorder): ");
        tree1.preorder();
        System.out.print("Cay ban dau (a) (duyet inorder): ");
        tree1.inorder(); 

        System.out.println("Xoa node 20...");
        tree1.delete(20);

        System.out.print("Cay ket qua (b) (duyet preorder): ");
        tree1.preorder(); 
        System.out.print("Cay ket qua (b) (duyet inorder): ");
        tree1.inorder(); 

        System.out.println("\n--- Kiem thu Truong hop 1 (Hinh 25.11) ---");
        
        Integer[] data2 = {20, 10, 40, 16, 30, 80, 27, 50};
        BST<Integer> tree2 = new BST<>(data2);
        
        System.out.print("Cay ban dau (a) (duyet preorder): ");
        tree2.preorder();
        System.out.print("Cay ban dau (a) (duyet inorder): ");
        tree2.inorder(); 

        System.out.println("Xoa node 10...");
        tree2.delete(10);

        System.out.print("Cay ket qua (b) (duyet preorder): ");
        tree2.preorder(); 
        System.out.print("Cay ket qua (b) (duyet inorder): ");
        tree2.inorder();
        
        System.out.println("\n--- Kiem thu Truong hop 1 (Xoa node la 16) ---");
        System.out.println("Xoa node 16...");
        tree2.delete(16);
        System.out.print("Cay ket qua (duyet preorder): ");
        tree2.preorder(); 
        System.out.print("Cay ket qua (duyet inorder): ");
        tree2.inorder();
    }
}