class EvenOddList {

    // Node class representing each element of the linked list
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;

    // Insert a new node at the beginning of the list
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = head;   // new node points to current head
        head = newNode;        // new node becomes the new head
    }

    // Function to place all even numbers first, then odd numbers
    public static Node segregateEvenOdd(Node head) {

        if (head == null) return head;  // empty list

        // These pointers will build two separate lists:
        // one for even numbers, one for odd numbers
        Node evenHead = null, evenTail = null;
        Node oddHead = null, oddTail = null;

        Node curr = head;

        // Traverse the original list
        while (curr != null) {

            // Check if current node contains an even number
            if (curr.data % 2 == 0) {

                // First even node
                if (evenHead == null) {
                    evenHead = curr;
                    evenTail = curr;
                } else {
                    // Append to even list
                    evenTail.next = curr;
                    evenTail = evenTail.next;
                }

            } else { // Odd number

                // First odd node
                if (oddHead == null) {
                    oddHead = curr;
                    oddTail = curr;
                } else {
                    // Append to odd list
                    oddTail.next = curr;
                    oddTail = oddTail.next;
                }
            }

            curr = curr.next; // Move to next node
        }

        // If no even numbers exist, return odd list as it is
        if (evenHead == null) return oddHead;

        // Join even list with odd list
        evenTail.next = oddHead;

        // Properly terminate the odd list
        if (oddTail != null) oddTail.next = null;

        // Return head of new modified list
        return evenHead;
    }

    // Print the linked list
    public static void print(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        EvenOddList llist = new EvenOddList();

        // Push elements (push inserts at head)
        llist.push(11);
        llist.push(10);
        llist.push(8);
        llist.push(6);
        llist.push(4);
        llist.push(2);
        llist.push(0);

        // Print original list
        print(head);

        // Segregate even and odd
        head = segregateEvenOdd(head);

        // Print modified list
        print(head);
    }
}
