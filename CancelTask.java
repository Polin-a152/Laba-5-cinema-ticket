public class CancelTask implements Runnable {

    private BookingService bookingService;

    public CancelTask(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            bookingService.cancelExpiredBookings();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
