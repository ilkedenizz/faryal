public class Task2Test {
    public static void main(String[] args) {
        BoardingQueue queue = new BoardingQueue();
        long baseTime = System.currentTimeMillis();

        // add 8 requests
        System.out.println("=== 1. Adding 8 Boarding Requests ===");
        queue.enqueue(new BoardingRequest(201, "TK1923", baseTime + 100));
        queue.enqueue(new BoardingRequest(202, "TK1923", baseTime + 200));
        queue.enqueue(new BoardingRequest(203, "TK2026", baseTime + 300));
        queue.enqueue(new BoardingRequest(204, "TK2026", baseTime + 400));
        queue.enqueue(new BoardingRequest(205, "TK1923", baseTime + 500));
        queue.enqueue(new BoardingRequest(206, "TK1923", baseTime + 600));
        queue.enqueue(new BoardingRequest(207, "TK2026", baseTime + 700));
        queue.enqueue(new BoardingRequest(208, "TK2026", baseTime + 800));
        System.out.println("Current Queue Size: " + queue.size());
        queue.printQueue();

        // dequeue 3 requests
        System.out.println("\n=== 2. Processing (Dequeue) 3 Passengers ===");
        for (int i = 0; i < 3; i++) {
            BoardingRequest processed = queue.dequeue();
            System.out.println("Processed: " + processed);
        }

        // print remaining queue
        System.out.println("\n=== 3. Remaining Queue (Size: " + queue.size() + ") ===");
        queue.printQueue();
    }
}