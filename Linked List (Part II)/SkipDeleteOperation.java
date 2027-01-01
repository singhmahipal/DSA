
class Assignment {

    public static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node push(Node head_ref, int data) {
        Node newNode = new Node(data);
        newNode.next = head_ref;
        head_ref = newNode;
        return head_ref;
    }

    public static void print(Node head) {
        Node t = head;
        while (t != null) {
            System.out.print(t.data + "->");
            t = t.next;
        }
        System.out.println("null");
    }

    public static void skipMDeleteN(Node head, int m, int n) {
        Node curr = head, t;

        int count;

        while (curr != null) {
            for (count = 1; count < m && curr != null; count++) {
                curr = curr.next;
            }

            if (curr == null) {
                return;
            }

            t = curr.next;
            for (count = 1; count <= n && t != null; count++) {
                t = t.next;
            }
            curr.next = t;
            curr = t;
        }
    }

    public static void main(String[] args) {
        Assignment list = new Assignment();

        Node head = null;
        int M = 2, N = 3;
        head = push(head, 10);
        head = push(head, 9);
        head = push(head, 8);
        head = push(head, 7);
        head = push(head, 6);
        head = push(head, 5);
        head = push(head, 4);
        head = push(head, 3);
        head = push(head, 2);
        head = push(head, 1);

        print(head);

        skipMDeleteN(head, 2, 3);
        print(head);
    }
}
