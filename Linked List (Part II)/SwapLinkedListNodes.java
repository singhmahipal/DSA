class SwapLinkedListNodes {

    // Node class: each node stores data and a pointer to the next node
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Head of the linked list
    public static Node head;

    /**
     * Push a new node at the beginning of the list.
     * Example: push(head, 3) on list 1->2 gives 3->1->2
     */
    public static Node push(Node head_ref, int data) {
        Node newNode = new Node(data); // create new node
        newNode.next = head_ref;       // new node points to old head
        head = newNode;                // update head
        return head;
    }

    /**
     * Swap two nodes in the linked list by changing links (NOT data).
     * x and y are the values of the nodes to swap.
     */
    public static void swapNode(int x, int y) {

        // If both keys are same, nothing to swap
        if (x == y) return;

        // prevX = node before X
        // currX = node containing value X
        Node prevX = null, currX = head;

        // prevY = node before Y
        // currY = node containing value Y
        Node prevY = null, currY = head;

        // -------- FIND NODE X --------
        while (currX != null && currX.data != x) {
            prevX = currX;       // move prevX forward
            currX = currX.next;  // move currX forward
        }

        // -------- FIND NODE Y --------
        while (currY != null && currY.data != y) {
            prevY = currY;       // move prevY forward
            currY = currY.next;  // move currY forward
        }

        // If either X or Y is not found, no swap
        if (currX == null || currY == null) return;

        // -------- RECONNECT PREVIOUS NODES --------

        // If X is not head, link prevX to currY
        if (prevX != null) {
            prevX.next = currY;
        } else {
            // X was head, so now Y becomes head
            head = currY;
        }

        // If Y is not head, link prevY to currX
        if (prevY != null) {
            prevY.next = currX;
        } else {
            // Y was head, so now X becomes head
            head = currX;
        }

        // -------- SWAP NEXT POINTERS --------
        // Swap the next pointers of currX and currY
        Node temp = currY.next;
        currY.next = currX.next;
        currX.next = temp;
    }

    /**
     * Print the linked list
     */
    public static void print(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println("");
    }

    public static void main(String[] args) {

        SwapLinkedListNodes list = new SwapLinkedListNodes();

        // Creating list: 1 2 3 4 5 6 7 8 9 10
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

        // Swap nodes containing values 5 and 10
        swapNode(5, 10);

        print(head);
    }
}
