public class PassengerList {

    private static class Node {
        final Passenger data;
        Node next;

        Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public PassengerList() {
        this.head = null;
        this.size = 0;
    }

    // add passenger
    public void addPassenger(Passenger p) {
        if (p == null) return;
        Node newNode = new Node(p);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // remove a passenger
    public boolean removePassenger(int id) {
        if (head == null) return false;

        if (head.data.getPassengerId() == id) {
            head = head.next;
            size--;
            return true;
        }

        Node current = head;
        while (current.next != null && current.next.data.getPassengerId() != id) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
            size--;
            return true;
        }

        return false;
    }

    // find a passenger
    public Passenger findPassenger(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getPassengerId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // prints all
    public void printList() {
        if (head == null) {
            System.out.println("Passenger list is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(" -> " + current.data);
            current = current.next;
        }
    }

    public int size() {
        return size;
    }

    // helper method
    public Passenger[] toArray() {
        Passenger[] arr = new Passenger[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }
}