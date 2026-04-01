class HashTable {
    int[] table;
    int size;

    HashTable(int size) {
        this.size = size;
        table = new int[size];
    }

    int hash(int key) {
        return key % size;
    }

    // 7. Добавление
    void insert(int key) {
        int index = hash(key);
        table[index] = key;
    }

    // 7. Удаление
    void delete(int key) {
        int index = hash(key);
        if (table[index] == key)
            table[index] = 0;
    }

    // Вывод
    void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(table[i] + " ");
        }
        System.out.println();
    }

    // 8. Сумма
    int sum() {
        int s = 0;
        for (int x : table)
            s += x;
        return s;
    }

    // 9. Min / Max
    int findMin() {
        int min = Integer.MAX_VALUE;
        for (int x : table)
            if (x != 0 && x < min)
                min = x;
        return min;
    }

    int findMax() {
        int max = Integer.MIN_VALUE;
        for (int x : table)
            if (x > max)
                max = x;
        return max;
    }

    // 10. Четные / нечетные
    void evenOdd() {
        System.out.print("Even: ");
        for (int x : table)
            if (x % 2 == 0 && x != 0)
                System.out.print(x + " ");

        System.out.println();

        System.out.print("Odd: ");
        for (int x : table)
            if (x % 2 != 0)
                System.out.print(x + " ");

        System.out.println();
    }
}