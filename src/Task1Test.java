public class Task1Test {
    public static void main(String[] args) {
        PassengerList list = new PassengerList();

        System.out.println("=== 1. Adding 5 Passengers ===");
        list.addPassenger(new Passenger(201, "Ayşe Beyza Ünal", "TK1923", "Economy", 3));
        list.addPassenger(new Passenger(202, "Zeynep Kaya", "TK1923", "Business", 1));
        list.addPassenger(new Passenger(203, "Mehmet Demir", "TK2026", "First", 1));
        list.addPassenger(new Passenger(204, "Elif Sahin", "TK2026", "Economy", 4));
        list.addPassenger(new Passenger(205, "Can Ozturk", "TK1923", "Business", 2));
        list.printList();

        System.out.println("\n=== 2. Removing Passenger ID 203 ===");
        boolean removed = list.removePassenger(203);
        System.out.println("Removed successfully: " + removed);

        System.out.println("\n=== 3. Searching Passenger ID 202 ===");
        Passenger found = list.findPassenger(202);
        System.out.println("Search Result: " + (found != null ? found : "Not found"));

        System.out.println("\n=== 4. Final Passenger List (Total: " + list.size() + ") ===");
        list.printList();
    }
}