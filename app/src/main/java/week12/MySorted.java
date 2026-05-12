package week12;

import java.util.*;

public class MySorted {

    MyTree root;
    int[] sortedArr;

    // Sort() -> Method Sorting menggunakan bubble sort
    void Sort(int[] arr) {
        int n = arr.length;

        // Exception: cek apakah n adalah Full Binary Tree yang valid
        // Valid hanya: 1, 3, 7, 15, 31 (2^level - 1)
        int level = (int)(Math.log(n + 1) / Math.log(2));
        if ((int)(Math.pow(2, level) - 1) != n) {
            throw new IllegalArgumentException(
                "Error: " + n + " bukan jumlah node Full Binary Tree yang valid!" +
                " Gunakan: 1, 3, 7, 15, atau 31"
            );
        }

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp   = arr[j];
                    arr[j]     = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        this.sortedArr = arr;
    }

    // makeTree() -> Buat Full Binary Tree dari sorted array
    MyTree makeTree(int[] arr, int left, int right) {
        if (left > right) return null;

        int mid         = (left + right) / 2;
        MyTree node     = new MyTree(arr[mid]);
        node.leftChild  = makeTree(arr, left, mid - 1);
        node.rightChild = makeTree(arr, mid + 1, right);
        return node;
    }

    // Traversal()
    void Traversal(MyTree root) {
        BFS(root);
        InOrder(root);
        PreOrder(root);
        PostOrder(root);
    }

    // BFS (Level Order)
    void BFS(MyTree root) {
        if (root == null) return;
        Queue<MyTree> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            MyTree node = queue.poll();
            System.out.print(node.Node + " ");
            if (node.leftChild  != null) queue.add(node.leftChild);
            if (node.rightChild != null) queue.add(node.rightChild);
        }
        System.out.println();
    }

    // PreOrder
    void PreOrder(MyTree node) {
        if (node == null) return;
        System.out.print(node.Node + " ");
        PreOrder(node.leftChild);
        PreOrder(node.rightChild);
    }

    // InOrder
    void InOrder(MyTree node) {
        if (node == null) return;
        InOrder(node.leftChild);
        System.out.print(node.Node + " ");
        InOrder(node.rightChild);
    }

    // PostOrder
    void PostOrder(MyTree node) {
        if (node == null) return;
        PostOrder(node.leftChild);
        PostOrder(node.rightChild);
        System.out.print(node.Node + " ");
    }
}