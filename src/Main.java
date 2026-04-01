public class Main {
    public static void main(String[] args) {

        System.out.println("=== BINARY TREE ===");

        BinaryTree tree = new BinaryTree();

        tree.insert(5);
        tree.insert(3);
        tree.insert(7);
        tree.insert(1);
        tree.insert(4);

        System.out.print("Tree: ");
        tree.print();

        System.out.println("Min: " + tree.findMin(tree.root));
        System.out.println("Max: " + tree.findMax(tree.root));

        tree.showEvenOdd();

        System.out.println("Height: " + tree.height());

        tree.delete(3);

        System.out.print("After delete: ");
        tree.print();

        System.out.println("Is empty: " + tree.isEmpty());

        System.out.println("\n=== HASH TABLE ===");

        HashTable h = new HashTable(7);

        h.insert(10);
        h.insert(20);
        h.insert(15);
        h.insert(7);

        System.out.print("Table: ");
        h.print();

        System.out.println("Sum: " + h.sum());

        System.out.println("Min: " + h.findMin());
        System.out.println("Max: " + h.findMax());

        h.evenOdd();

        h.delete(10);

        System.out.print("After delete: ");
        h.print();
    }
}