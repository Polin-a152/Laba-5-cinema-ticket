import java.util.ArrayList;
import java.util.List;

public class BookingService {

    private Hall hall;
    private List<Booking> bookings;

    private int nextBookingId = 1;
    private int successfulBookings = 0;
    private int failedBookings = 0;
    private long reservationTime;

    public BookingService(Hall hall, long reservationTime) {
        this.hall = hall;
        this.reservationTime = reservationTime;
        bookings = new ArrayList<>();
    }

    public synchronized Booking createBooking(
            String userName,
            int row,
            int firstSeat,
            int seatCount) {

        cancelExpiredBookings();

        if (seatCount <= 0) {
            failedBookings++;
            return null;
        }

        if (row < 1) {
            failedBookings++;
            return null;
        }

        if (row > hall.getRowCount()) {
            failedBookings++;
            return null;
        }

        if (firstSeat < 1) {
            failedBookings++;
            return null;
        }

        if (firstSeat + seatCount - 1 > hall.getSeatsPerRow()) {
            failedBookings++;
            return null;
        }

        List<Seat> selectedSeats = new ArrayList<>();

        for (int i = 0; i < seatCount; i++) {
            Seat seat = hall.getSeat(row, firstSeat + i);

            if (seat == null) {
                failedBookings++;
                return null;
            }

            if (!seat.isAvailable()) {
                failedBookings++;
                return null;
            }

            selectedSeats.add(seat);
        }

        for (int i = 0; i < selectedSeats.size(); i++) {
            selectedSeats.get(i).setStatus("Забронировано");
        }

        long expirationTime =
                System.currentTimeMillis() + reservationTime * 1000;

        Booking newBooking = new Booking(
                nextBookingId,
                userName,
                selectedSeats,
                expirationTime
        );

        bookings.add(newBooking);
        nextBookingId++;
        successfulBookings++;

        return newBooking;
    }

    public synchronized boolean confirmPayment(int bookingId) {
        cancelExpiredBookings();

        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);

            if (booking.getBookingId() == bookingId) {
                if (booking.getStatus().equals("Ожидает оплаты")) {
                    List<Seat> seats = booking.getSelectedSeats();

                    for (int j = 0; j < seats.size(); j++) {
                        seats.get(j).setStatus("Продано");
                    }

                    booking.setStatus("Оплачено");
                    return true;
                }
            }
        }

        return false;
    }

    public synchronized boolean cancelBooking(int bookingId) {
        cancelExpiredBookings();

        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);

            if (booking.getBookingId() == bookingId) {
                if (booking.getStatus().equals("Ожидает оплаты")) {
                    List<Seat> seats = booking.getSelectedSeats();

                    for (int j = 0; j < seats.size(); j++) {
                        seats.get(j).setStatus("Свободно");
                    }

                    booking.setStatus("Отменено");
                    return true;
                }
            }
        }

        return false;
    }

    public synchronized void cancelExpiredBookings() {
        long currentTime = System.currentTimeMillis();

        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);

            if (booking.getStatus().equals("Ожидает оплаты")) {

                if (currentTime >= booking.getExpirationTime()) {
                    List<Seat> seats = booking.getSelectedSeats();

                    for (int j = 0; j < seats.size(); j++) {
                        seats.get(j).setStatus("Свободно");
                    }

                    booking.setStatus("Время истекло");
                }
            }
        }
    }

    public synchronized List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    public synchronized void displayStatistics() {
        System.out.println();
        System.out.println("========== СТАТИСТИКА ==========");
        System.out.println("Успешные бронирования: " + successfulBookings);
        System.out.println("Неуспешные бронирования: " + failedBookings);
        System.out.println("Всего попыток: " + (successfulBookings + failedBookings));
        System.out.println("================================");
    }
}
