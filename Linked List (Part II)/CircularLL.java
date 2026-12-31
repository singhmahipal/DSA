class CircularLL {

    // ---------------------------------------------------------
    // Node structure for circular linked list
    // ---------------------------------------------------------
    public static class Node {
        int data;   // value stored in the node
        Node next;  // pointer to the next node
    }

    // ---------------------------------------------------------
    // Add first node to an empty circular linked list
    // ---------------------------------------------------------
    public static Node addToEmpty(Node last, int data) {

        // If list is not empty, do nothing
        if (last != null)
            return last;

        // Create the first node
        Node newNode = new Node();
        newNode.data = data;

        // Since this is the only node, it points to itself
        last = newNode;
        newNode.next = last;

        return last;   // last points to the only node
    }

    // ---------------------------------------------------------
    // Add a node at the front (beginning) of the circular list
    // ---------------------------------------------------------
    public static Node addFront(Node last, int data) {

        // If list is empty, simply add the first node
        if (last == null)
            return addToEmpty(last, data);

        // Create new node
        Node newNode = new Node();
        newNode.data = data;

        // Insert new node after last (which is effectively front)
        newNode.next = last.next;
        last.next = newNode;

        return last;   // last remains same
    }

    // ---------------------------------------------------------
    // Add a node at the end of the circular list
    // ---------------------------------------------------------
    public static Node addEnd(Node last, int data) {

        // If list is empty, add first node
        if (last == null)
            return addToEmpty(last, data);

        Node newNode = new Node();
        newNode.data = data;

        // Insert new node after last
        newNode.next = last.next;
        last.next = newNode;

        // Update last to new node
        last = newNode;

        return last;
    }

    // ---------------------------------------------------------
    // Add a node AFTER a given item in the circular list
    // ---------------------------------------------------------
    public static Node addAfter(Node last, int data, int item) {

        // If list is empty, cannot insert
        if (last == null)
            return null;

        Node p = last.next;

        // Traverse entire circular list
        do {
            // If item is found
            if (p.data == item) {

                Node newNode = new Node();
                newNode.data = data;

                // Insert newNode after p
                newNode.next = p.next;
                p.next = newNode;

                // If insertion happened after last, update last
                if (p == last)
                    last = newNode;

                return last;   // FIX: stop after successful insertion
            }

            p = p.next;

        } while (p != last.next);

        // Item not found
        System.out.println(item + " given node is not present in the list");
        return last;
    }

    // ---------------------------------------------------------
    // Delete a node with given key from circular linked list
    // ---------------------------------------------------------
    public static Node deleteNode(Node last, int key) {

        // Case 1: empty list → nothing to delete
        if (last == null)
            return null;

        // Case 2: only one node AND it matches key
        // last.next == last means only one node
        if (last.data == key && last.next == last)
            return null;   // deleting the only node → list becomes empty

        Node temp = last;

        // -----------------------------------------------------
        // Case 3: deleting the LAST node
        // -----------------------------------------------------
        if (last.data == key) {

            // Find node BEFORE last
            while (temp.next != last)
                temp = temp.next;

            // Bypass last node
            temp.next = last.next;

            // Update last to first node
            last = temp.next;

            return last;
        }

        // -----------------------------------------------------
        // Case 4: deleting any other node (not last)
        // -----------------------------------------------------

        // Traverse until we find node whose next contains key
        while (temp.next != last && temp.next.data != key)
            temp = temp.next;

        // If key found, delete the node
        if (temp.next.data == key)
            temp.next = temp.next.next;

        return last;
    }

    // ---------------------------------------------------------
    // Traverse and print circular linked list
    // ---------------------------------------------------------
    public static void traverse(Node last) {

        if (last == null) {
            System.out.println("list is empty");
            return;
        }

        Node p = last.next;   // start from first node

        // Loop until we return to first node
        do {
            System.out.print(p.data + " ");
            p = p.next;
        } while (p != last.next);

        System.out.println();
    }

    // ---------------------------------------------------------
    // Main method to test operations
    // ---------------------------------------------------------
    public static void main(String[] args) {

        Node last = null;

        last = addToEmpty(last, 8);     // list: 8
        last = addFront(last, 2);       // list: 2 8
        last = addEnd(last, 10);        // list: 2 8 10
        last = addAfter(last, 9, 8);    // list: 2 8 9 10

        traverse(last);                 // prints: 2 8 9 10

        last = deleteNode(last, 2);     // delete front node

        traverse(last);                 // prints: 8 9 10
    }
}
