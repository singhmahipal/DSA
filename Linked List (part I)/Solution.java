
public class Solution {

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
    public static int size;

    public void addFirst(int data) {
        //step1- create new node
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step2- newNode next = head : link
        newNode.next = head;

        //step3- head = newNode
        head = newNode;
    }

    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        size++;

        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        // i = idx-1; temp = prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void addLast(int data) {
        //step1- create new node
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
        }

        //step2 - tail next = newNode
        tail.next = newNode;

        //step3 - tail = newNode
        tail = newNode;
    }

    public int removeFirst() {
        if (size == 0) {
            System.out.println("list is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int removeLast() {
        if (size == 0) {
            System.out.println("list is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }

        int val = prev.next.data;
        prev.next = null;
        size--;
        tail = prev;
        return val;
    }

    public int itrSearch(int key) {
        int idx = 0;
        Node temp = head;

        while (temp != null) {
            if (temp.data == key) {
                return idx; // key found
            }
            temp = temp.next;
            idx++;
        }

        return -1; // key not found
    }

    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = helper(head.next, key);

        if (idx == -1) {
            return -1;
        }

        return idx + 1;
    }

    public int rcsSearch(int key) {
        return helper(head, key);
    }

    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void deleteNthFromEnd(int n) {
        if (n == size) {
            head = head.next;
            return;
        }

        //sz-n
        int i = 1;
        int iToFind = size - n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
    }

    public Node findMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public boolean checkPalindrome() {
        Node mid = findMid(head); //mid

        //reverse
        Node prev = null;
        Node curr = mid;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // check left vs right
        Node left = head;
        Node right = prev;

        while (right != null) {
            if (left.data != right.data) {
                return false;
            }

            left = left.next;
            right = right.next;
        }

        return true;
    }

    public void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Solution ll = new Solution();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(1);
        // ll.addLast(4);
        // ll.add(2, 9);

        // System.out.println("size = "+size);
        // ll.print();
        // System.out.println(ll.rcsSearch(9));
        // System.out.println(ll.rcsSearch(10));
        // ll.reverse();
        // ll.deleteNthFromEnd(2);
        ll.print();
        System.out.println(ll.checkPalindrome());
    }
}
