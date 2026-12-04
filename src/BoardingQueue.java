public class BoardingQueue {

    private static class Node {
        final BoardingRequest data;
        Node next;

        Node(BoardingRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public BoardingQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // add request to rear
    public void enqueue(BoardingRequest request) {
        if (request == null) return;
        Node newNode = new Node(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // remove first request
    public BoardingRequest dequeue() {
        if (front == null) {
            return null;
        }
        BoardingRequest removedData = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return removedData;
    }

    // get queue size
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // print queue elements
    public void printQueue() {
        if (front == null) {
            System.out.println("Boarding queue is empty.");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.println(" -> " + current.data);
            current = current.next;
        }
    }
}