public class Task4Test {
    public static void main(String[] args) {
        AirportSystem system = new AirportSystem();
        long baseTime = System.currentTimeMillis();

        // 1. add 10 passengers
        System.out.println("=== 1. Adding 10 Passengers ===");
        system.addPassenger(new Passenger(301, "Ahmet Yilmaz", "TK1923", "Economy", 3));
        system.addPassenger(new Passenger(302, "Zeynep Kaya", "TK1923", "Business", 2));
        system.addPassenger(new Passenger(303, "Mehmet Demir", "TK2026", "First", 1));
        system.addPassenger(new Passenger(304, "Elif Sahin", "TK2026", "Economy", 4));
        system.addPassenger(new Passenger(305, "Can Ozturk", "TK1923", "Business", 2));
        system.addPassenger(new Passenger(306, "Selin Aydin", "TK2026", "First", 1));
        system.addPassenger(new Passenger(307, "Burak Celik", "TK1923", "Economy", 3));
        system.addPassenger(new Passenger(308, "Deniz Arslan", "TK2026", "Business", 2));
        system.addPassenger(new Passenger(309, "Ece Yildiz", "TK1923", "Economy", 4));
        system.addPassenger(new Passenger(310, "Kaan Koc", "TK2026", "First", 1));

        // 2. add 5 boarding requests
        System.out.println("=== 2. Adding 5 Boarding Requests ===");
        system.addBoardingRequest(new BoardingRequest(301, "TK1923", baseTime + 100));
        system.addBoardingRequest(new BoardingRequest(302, "TK1923", baseTime + 200));
        system.addBoardingRequest(new BoardingRequest(303, "TK2026", baseTime + 300));
        system.addBoardingRequest(new BoardingRequest(304, "TK2026", baseTime + 400));
        system.addBoardingRequest(new BoardingRequest(305, "TK1923", baseTime + 500));

        // 3. add 2 initial boarding records
        System.out.println("=== 3. Adding 2 Initial Boarding Records ===");
        system.addBoardingRecord(new BoardingRecord(306, "TK2026", baseTime + 50));
        system.addBoardingRecord(new BoardingRecord(310, "TK2026", baseTime + 80));

        // 4. process 4 boarding requests
        System.out.println("\n=== 4. Processing 4 Boarding Requests ===");
        for (int i = 0; i < 4; i++) {
            system.processBoardingRequest();
        }

        // 5. print final system state
        system.printSystemState();

        // 6. sort and print passengers by ticket class
        system.sortAndPrintPassengersByClass();
    }
}