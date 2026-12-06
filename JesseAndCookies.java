import java.util.*;

public class JesseAndCookies {

    public static int cookies(int k, List<Integer> A) {
        PriorityQueue<Integer> pqueue = new PriorityQueue<>(A);
        int operations = 0;

        while (pqueue.size() >= 2 && pqueue.peek() < k) {
            int m1 = pqueue.poll();
            int m2 = pqueue.poll();
            int newCookie = m1 + 2 * m2;
            pqueue.add(newCookie);
            operations++;
        }

        if (!pqueue.isEmpty() && pqueue.peek() >= k) {
            return operations;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int N = scanner.nextInt();
        int K = scanner.nextInt();

        PriorityQueue<Integer> pqueue = new PriorityQueue<>(Math.max(1, N));
        for (int i = 0; i < N; i++) {
            pqueue.add(scanner.nextInt());
        }
        scanner.close();

        int operations = 0;
        while (pqueue.size() >= 2 && pqueue.peek() < K) {
            int m1 = pqueue.poll();
            int m2 = pqueue.poll();
            pqueue.add(m1 + 2 * m2);
            operations++;
        }

        if (!pqueue.isEmpty() && pqueue.peek() >= K) {
            System.out.println(operations);
        } else {
            System.out.println(-1);
        }
    }
}
