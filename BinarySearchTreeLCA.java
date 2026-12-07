import java.util.*;

class Node {
    Node left;
    Node right;
    int data;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

public class BinarySearchTreeLCA {

    public static Node lca(Node root, int v1, int v2) {
        if (root == null) {
            return null;
        }
        // Neu ca 2 gia tri deu nho hon root -> nam o cay con ben trai
        if (v1 < root.data && v2 < root.data) {
            return lca(root.left, v1, v2);
        }
        // Neu ca 2 gia tri deu lon hon root -> nam o cay con ben phai
        if (v1 > root.data && v2 > root.data) {
            return lca(root.right, v1, v2);
        }
        // Nguoc lai, root chinh la to tien chung gan nhat
        return root;
    }

    public static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data <= root.data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if (!scan.hasNextInt()) {
            scan.close();
            return;
        }
        int t = scan.nextInt();
        Node root = null;
        while (t-- > 0) {
            int data = scan.nextInt();
            root = insert(root, data);
        }
        int v1 = scan.nextInt();
        int v2 = scan.nextInt();
        scan.close();
        Node ans = lca(root, v1, v2);
        if (ans != null) {
            System.out.println(ans.data);
        }
    }
}
