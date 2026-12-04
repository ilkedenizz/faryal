public class AirportSystem {
    private final PassengerList passengerList;
    private final BoardingQueue boardingQueue;
    private final BoardingStack boardingStack;

    public AirportSystem() {
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
    }

    // register passenger to system
    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
    }

    // add request to boarding queue
    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }

    // push completed record to stack
    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    // process next request in queue and push to stack
    public void processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();
        if (request == null) {
            System.out.println("No pending boarding requests to process.");
            return;
        }

        Passenger passenger = passengerList.findPassenger(request.getPassengerId());
        String passengerInfo = (passenger != null) ? passenger.getName() : "Unknown Passenger";

        BoardingRecord completedRecord = new BoardingRecord(
                request.getPassengerId(),
                request.getFlightNumber(),
                System.currentTimeMillis()
        );
        boardingStack.push(completedRecord);

        System.out.println("Processed Boarding -> ID: " + request.getPassengerId()
                + " (" + passengerInfo + "), Flight: " + request.getFlightNumber());
    }

    // assign priority rank to ticket class
    private int getClassPriority(String ticketClass) {
        if (ticketClass == null) return 4;
        switch (ticketClass.toLowerCase()) {
            case "first":
                return 1;
            case "business":
                return 2;
            case "economy":
                return 3;
            default:
                return 4;
        }
    }

    // sort passengers by ticket class using insertion sort - O(n^2)
    public void sortAndPrintPassengersByClass() {
        Passenger[] passengers = passengerList.toArray();
        int n = passengers.length;

        for (int i = 1; i < n; i++) {
            Passenger key = passengers[i];
            int keyPriority = getClassPriority(key.getTicketClass());
            int j = i - 1;

            while (j >= 0 && getClassPriority(passengers[j].getTicketClass()) > keyPriority) {
                passengers[j + 1] = passengers[j];
                j--;
            }
            passengers[j + 1] = key;
        }

        System.out.println("--- Passengers Sorted by Ticket Class (First -> Business -> Economy) ---");
        for (Passenger p : passengers) {
            System.out.println(" -> " + p);
        }
    }

    // print full state of all structures
    public void printSystemState() {
        System.out.println("\n================ CURRENT AIRPORT SYSTEM STATE ================");
        System.out.println("[1] Registered Passengers (Linked List - Total: " + passengerList.size() + "):");
        passengerList.printList();

        System.out.println("\n[2] Waiting Boarding Queue (FIFO - Total: " + boardingQueue.size() + "):");
        boardingQueue.printQueue();

        System.out.println("\n[3] Completed Boarding Records (LIFO Stack - Total: " + boardingStack.size() + "):");
        boardingStack.printStack();
        System.out.println("==============================================================\n");
    }
}