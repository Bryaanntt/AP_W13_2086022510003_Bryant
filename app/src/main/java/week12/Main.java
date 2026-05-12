package week12;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc        = new Scanner(System.in);
        MySorted mySorted = new MySorted();

        // User input jumlah angka dengan validasi Full Binary Tree
        int n = 0;
        while (true) {
            System.out.print("Masukkan jumlah angka (valid: 1, 3, 7, 15, 31): ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                sc.nextLine();

                // Cek apakah n lebih dari 0
                if (n <= 0) {
                    System.out.println("Error: Jumlah angka harus lebih dari 0!");
                    continue;
                }

                // Cek apakah n adalah Full Binary Tree yang valid (2^level - 1)
                int level = (int)(Math.log(n + 1) / Math.log(2));
                if ((int)(Math.pow(2, level) - 1) != n) {
                    System.out.println("Error: " + n + " bukan jumlah node Full Binary Tree yang valid!");
                    System.out.println("Gunakan: 1, 3, 7, 15, atau 31");
                    continue;
                }

                break;

            } else {
                System.out.println("Error: '" + sc.next() + "' bukan angka!");
            }
        }

        // Input angka sebanyak n dengan validasi hasNextInt()
        int[] inputArr = new int[n];
        System.out.print("Masukkan " + n + " angka: ");

        int i = 0;
        while (i < n) {
            if (sc.hasNextInt()) {
                inputArr[i] = sc.nextInt();
                i++;
            } else {
                System.out.println("Error: '" + sc.next() + "' bukan angka! Ulangi semua input:");
                sc.nextLine();
                i = 0;
                inputArr = new int[n];
                System.out.print("Masukkan " + n + " angka: ");
            }
        }
        sc.nextLine();

        // Panggil Exception dan Panggil method Sort
        try {
            mySorted.Sort(inputArr);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            sc.close();
            return;
        }

        System.out.print("Sorted Array: ");
        for (int num : mySorted.sortedArr) System.out.print(num + " ");
        System.out.println();

        // Panggil makeTree
        mySorted.root = mySorted.makeTree(mySorted.sortedArr, 0, mySorted.sortedArr.length - 1);
        System.out.println("Tree built successfully.");

        // Pesan jika user ingin di print traversal
        String answer = "";
        while (true) {
            System.out.print("Do you want to see the print results? (yes/no): ");
            answer = sc.nextLine().trim();
            if (answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("no")) {
                break;
            } else {
                System.out.println("Error: Jawab dengan 'yes' atau 'no' saja!");
            }
        }

        // if (yes)
        if (answer.equalsIgnoreCase("yes")) {

            System.out.println("\nTraversals");

            // Levelorder (BFS)
            System.out.print("Level-order Traversal: ");
            mySorted.BFS(mySorted.root);

            // Inorder
            System.out.print("In-order Traversal:    ");
            mySorted.InOrder(mySorted.root);
            System.out.println();

            // Preorder
            System.out.print("Pre-order Traversal:   ");
            mySorted.PreOrder(mySorted.root);
            System.out.println();

            // Postorder
            System.out.print("Post-order Traversal:  ");
            mySorted.PostOrder(mySorted.root);
            System.out.println();

        } else {
            System.out.println("Program selesai.");
        }

        sc.close();
    }
}