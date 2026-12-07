import java.util.*;

public class FindTheRunningMedianBST {

    static class Element implements Comparable<Element> {
        int value;
        int index;

        Element(int value, int index) {
            this.value = value;
            this.index = index;
        }

        @Override
        public int compareTo(Element other) {
            if (this.value != other.value) {
                return Integer.compare(this.value, other.value);
            }
            return Integer.compare(this.index, other.index);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        TreeSet<Element> treeSet = new TreeSet<>();
        Element mid1 = null;
        Element mid2 = null;

        for (int i = 0; i < n; i++) {
            int val = scanner.nextInt();
            Element curr = new Element(val, i);
            treeSet.add(curr);

            if (i == 0) {
                mid1 = curr;
                mid2 = curr;
            } else if (i % 2 == 1) {
                // Chuyen tu so luong le (2k+1) sang chan (2k+2)
                if (curr.compareTo(mid1) < 0) {
                    mid1 = treeSet.lower(mid1);
                } else {
                    mid2 = treeSet.higher(mid2);
                }
            } else {
                // Chuyen tu so luong chan (2k) sang le (2k+1)
                if (curr.compareTo(mid1) < 0) {
                    mid2 = mid1;
                } else if (curr.compareTo(mid2) > 0) {
                    mid1 = mid2;
                } else {
                    mid1 = curr;
                    mid2 = curr;
                }
            }

            double median = (mid1.value + mid2.value) / 2.0;
            System.out.printf(Locale.US, "%.1f%n", median);
        }
        scanner.close();
    }
}
