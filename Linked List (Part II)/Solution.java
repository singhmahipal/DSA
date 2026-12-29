
class Solution {

    public static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public int size;

    public static boolean detectCycle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void rmvCycle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                slow = head;
                Node prev = null;
                while (slow != fast) {
                    slow = slow.next;
                    prev = fast;
                    fast = fast.next;
                }
                prev.next = null;
                return;
            }
        }
    }

    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next;
    }

    public static Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node mid = findMid(head); // find mid

        // left & right MS
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        return merge(newLeft, newRight);
    }

    public void zigZag() {
        //find mid
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node mid = slow;

        //reverse 2nd half
        Node prev = null;
        Node curr = mid.next;
        mid.next = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node left = head;
        Node right = prev;
        Node nextL, nextR;

        //merge zigzag
        while (left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;
            left = nextL;
            right = nextR;
        }

    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // LinkedList<Integer> ll = new LinkedList<>();

        // //add
        // ll.addFirst(1);
        // ll.addFirst(0);
        // ll.addLast(2);
        // ll.addLast(3);
        // System.out.println(ll);
        // //remove
        // ll.removeFirst();
        // ll.removeLast();
        // System.out.println(ll);
        // head = new Node(1);
        // Node temp = new Node(2);
        // head.next = temp;
        // temp.next = new Node(3);
        // temp.next.next = new Node(4);
        // head.next.next.next = temp;
        // System.out.println(detectCycle());
        // rmvCycle();
        // System.out.println(detectCycle());
        // head = new Node(6);
        // head.next = new Node(5);
        // head.next.next = new Node(4);
        // head.next.next.next = new Node(3);
        // head.next.next.next.next = new Node(2);
        // head.next.next.next.next.next = new Node(1);
        // Node temp = head;
        // while (temp != null) {
        //     System.out.print(temp + "=>");
        //     temp = temp.next;
        // }
        // System.out.println("null");
        // head = mergeSort(head);
        // Node temp = head;
        // while (temp != null) {
        //     System.out.print(temp.data + "=>");
        //     temp = temp.next;
        // }
        // System.out.println("null");
        Solution ll = new Solution();

        // Create list: 5 -> 4 -> 3 -> 2 -> 1 -> null
        head = new Node(5);
        head.next = new Node(4);
        head.next.next = new Node(3);
        head.next.next.next = new Node(2);
        head.next.next.next.next = new Node(1);

        ll.print();   // Output: 5 -> 4 -> 3 -> 2 -> 1 -> null
        ll.zigZag();
        ll.print();   // Output: 5 -> 1 -> 4 -> 2 -> 3 -> null
    }
}
