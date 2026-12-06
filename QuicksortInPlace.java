import java.util.*;

public class QuicksortInPlace {

    public static void quickSort(int[] ar, int low, int high) {
        if (low < high) {
            int p = partition(ar, low, high);
            printArray(ar);
            quickSort(ar, low, p - 1);
            quickSort(ar, p + 1, high);
        }
    }

    private static int partition(int[] ar, int low, int high) {
        int pivot = ar[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (ar[j] <= pivot) {
                swap(ar, i, j);
                i++;
            }
        }
        swap(ar, i, high);
        return i;
    }

    private static void swap(int[] ar, int i, int j) {
        int temp = ar[i];
        ar[i] = ar[j];
        ar[j] = temp;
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
        quickSort(ar, 0, n - 1);
        in.close();
    }
}
