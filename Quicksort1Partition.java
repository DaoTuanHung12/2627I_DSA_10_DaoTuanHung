import java.util.*;

public class Quicksort1Partition {

    public static void partition(int[] ar) {
        if (ar == null || ar.length == 0) {
            return;
        }
        int pivot = ar[0];
        List<Integer> left = new ArrayList<>();
        List<Integer> equal = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        for (int num : ar) {
            if (num < pivot) {
                left.add(num);
            } else if (num > pivot) {
                right.add(num);
            } else {
                equal.add(num);
            }
        }

        int idx = 0;
        for (int num : left) {
            ar[idx++] = num;
        }
        for (int num : equal) {
            ar[idx++] = num;
        }
        for (int num : right) {
            ar[idx++] = num;
        }

        printArray(ar);
    }

    private static void printArray(int[] ar) {
        for (int i = 0; i < ar.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(ar[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) {
            in.close();
            return;
        }
        int n = in.nextInt();
        int[] ar = new int[n];
        for (int i = 0; i < n; i++) {
            ar[i] = in.nextInt();
        }
        partition(ar);
        in.close();
    }
}
