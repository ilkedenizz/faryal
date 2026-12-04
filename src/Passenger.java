public class Passenger {
    private final int passengerId;
    private final String name;
    private final String flightNumber;
    private final String ticketClass;
    private final int boardingGroup;

    public Passenger(int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getTicketClass() {
        return ticketClass;
    }

    public int getBoardingGroup() {
        return boardingGroup;
    }

    @Override
    public String toString() {
        return String.format("Passenger[ID=%d, Name='%s', Flight='%s', Class='%s', Group=%d]",
                passengerId, name, flightNumber, ticketClass, boardingGroup);
    }
}