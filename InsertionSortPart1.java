import java.util.*;

public class InsertionSortPart1 {

    public static void insertIntoSorted(int[] arr) {
        int n = arr.length;
        if (n <= 1) {
            printArray(arr);
            return;
        }
        int target = arr[n - 1];
        int i = n - 2;
        while (i >= 0 && arr[i] > target) {
            arr[i + 1] = arr[i];
            printArray(arr);
            i--;
        }
        arr[i + 1] = target;
        printArray(arr);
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
        int s = in.nextInt();
        int[] ar = new int[s];
        for (int i = 0; i < s; i++) {
            ar[i] = in.nextInt();
        }
        insertIntoSorted(ar);
        in.close();
    }
}
