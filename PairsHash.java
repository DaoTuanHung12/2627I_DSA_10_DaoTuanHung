import java.util.*;

public class PairsHash {

    public static int pairs(int k, List<Integer> arr) {
        Set<Integer> seen = new HashSet<>();
        int count = 0;

        for (int num : arr) {
            if (seen.contains(num - k)) {
                count++;
            }
            if (seen.contains(num + k)) {
                count++;
            }
            seen.add(num);
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        List<Integer> arr = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            arr.add(scanner.nextInt());
        }
        scanner.close();

        System.out.println(pairs(k, arr));
    }
}
