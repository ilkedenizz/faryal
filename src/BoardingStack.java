public class BoardingStack {

    private static class Node {
        final BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int size;

    public BoardingStack() {
        this.top = null;
        this.size = 0;
    }

    // push record to top
    public void push(BoardingRecord record) {
        if (record == null) return;
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // pop top record
    public BoardingRecord pop() {
        if (top == null) {
            return null;
        }
        BoardingRecord poppedData = top.data;
        top = top.next;
        size--;
        return poppedData;
    }

    // view top record without removing
    public BoardingRecord peek() {
        return (top != null) ? top.data : null;
    }

    // get stack size
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // print stack
    public void printStack() {
        if (top == null) {
            System.out.println("Boarding stack is empty.");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.println(" -> " + current.data);
            current = current.next;
        }
    }
}