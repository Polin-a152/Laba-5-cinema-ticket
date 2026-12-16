import java.util.List;

public class Booking {

    private int bookingId;
    private String userName;
    private List<Seat> selectedSeats;
    private long expirationTime;
    private String status;

    public Booking(
            int bookingId,
            String userName,
            List<Seat> selectedSeats,
            long expirationTime) {

        this.bookingId = bookingId;
        this.userName = userName;
        this.selectedSeats = selectedSeats;
        this.expirationTime = expirationTime;
        this.status = "Ожидает оплаты";
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getUserName() {
        return userName;
    }

    public List<Seat> getSelectedSeats() {
        return selectedSeats;
    }

    public long getExpirationTime() {
        return expirationTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
