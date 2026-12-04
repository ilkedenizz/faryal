public class Task3Test {
    public static void main(String[] args) {
        BoardingStack stack = new BoardingStack();
        long baseTime = System.currentTimeMillis();

        // push 5 records
        System.out.println("=== 1. Adding 5 Boarding Records ===");
        stack.push(new BoardingRecord(201, "TK1923", baseTime + 100));
        stack.push(new BoardingRecord(202, "TK1923", baseTime + 200));
        stack.push(new BoardingRecord(203, "TK2026", baseTime + 300));
        stack.push(new BoardingRecord(204, "TK2026", baseTime + 400));
        stack.push(new BoardingRecord(205, "TK1923", baseTime + 500));
        stack.printStack();

        System.out.println("\nTop Record (Peek): " + stack.peek());

        // pop 2 records
        System.out.println("\n=== 2. Processing (Pop) 2 Records ===");
        for (int i = 0; i < 2; i++) {
            BoardingRecord popped = stack.pop();
            System.out.println("Popped: " + popped);
        }

        // print remaining stack
        System.out.println("\n=== 3. Remaining Stack (Size: " + stack.size() + ") ===");
        stack.printStack();
    }
}