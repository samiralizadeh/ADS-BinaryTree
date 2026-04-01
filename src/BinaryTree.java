class BinaryTree {

    class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    Node root;

    // 1. Вставка
    Node insert(Node root, int value) {
        if (root == null) return new Node(value);

        if (value < root.data)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);

        return root;
    }

    void insert(int value) {
        root = insert(root, value);
    }

    // Вывод
    void print(Node root) {
        if (root == null) return;
        print(root.left);
        System.out.print(root.data + " ");
        print(root.right);
    }

    void print() {
        print(root);
        System.out.println();
    }

    // 2. Удаление
    Node delete(Node root, int value) {
        if (root == null) return null;

        if (value < root.data)
            root.left = delete(root.left, value);
        else if (value > root.data)
            root.right = delete(root.right, value);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            root.data = findMin(root.right);
            root.right = delete(root.right, root.data);
        }
        return root;
    }

    void delete(int value) {
        root = delete(root, value);
    }

    // 3. Четные / нечетные
    int even = 0, odd = 0;

    void countEvenOdd(Node root) {
        if (root == null) return;

        if (root.data % 2 == 0) even++;
        else odd++;

        countEvenOdd(root.left);
        countEvenOdd(root.right);
    }

    void showEvenOdd() {
        even = 0;
        odd = 0;
        countEvenOdd(root);
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }

    // 4. Min / Max
    int findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root.data;
    }

    int findMax(Node root) {
        while (root.right != null)
            root = root.right;
        return root.data;
    }

    // 5. Пустота + очистка
    boolean isEmpty() {
        return root == null;
    }

    void clear() {
        root = null;
    }

    // 6. Высота
    int height(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    int height() {
        return height(root);
    }
}