public class BoardingRecord {
    private final int passengerId;
    private final String flightNumber;
    private final long requestTime;

    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return String.format("BoardingRecord[PassengerID=%d, Flight='%s', Time=%d]",
                passengerId, flightNumber, requestTime);
    }
}