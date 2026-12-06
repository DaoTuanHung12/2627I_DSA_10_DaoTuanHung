import java.util.*;

public class QueueUsingTwoStacks {
    private Deque<Integer> stackNewest = new ArrayDeque<>();
    private Deque<Integer> stackOldest = new ArrayDeque<>();

    // 1 x: Enqueue element x into the end of the queue
    public void enqueue(int x) {
        stackNewest.push(x);
    }

    // Chuyen phan tu tu stackNewest sang stackOldest khi can lay/xoa phan tu dau hang doi
    private void shiftStacks() {
        if (stackOldest.isEmpty()) {
            while (!stackNewest.isEmpty()) {
                stackOldest.push(stackNewest.pop());
            }
        }
    }

    // 2: Dequeue the element at the front of the queue
    public Integer dequeue() {
        shiftStacks();
        if (stackOldest.isEmpty()) {
            return null;
        }
        return stackOldest.pop();
    }

    // Lay gia tri phan tu dau hang doi
    public Integer peek() {
        shiftStacks();
        if (stackOldest.isEmpty()) {
            return null;
        }
        return stackOldest.peek();
    }

    // 3: Print the element at the front of the queue (tu dau den cuoi)
    public void print() {
        shiftStacks();
        List<Integer> result = new ArrayList<>();
        for (int val : stackOldest) {
            result.add(val);
        }
        List<Integer> tail = new ArrayList<>(stackNewest);
        Collections.reverse(tail);
        result.addAll(tail);

        for (int i = 0; i < result.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result.get(i));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int q = scanner.nextInt();
        QueueUsingTwoStacks queue = new QueueUsingTwoStacks();

        for (int i = 0; i < q; i++) {
            int type = scanner.nextInt();
            if (type == 1) {
                int x = scanner.nextInt();
                queue.enqueue(x);
            } else if (type == 2) {
                queue.dequeue();
            } else if (type == 3) {
                Integer front = queue.peek();
                if (front != null) {
                    System.out.println(front);
                }
            } else if (type == 4) {
                queue.print();
            }
        }
        scanner.close();
    }
}
