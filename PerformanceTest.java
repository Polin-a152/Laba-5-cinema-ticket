public class PerformanceTest {

    public static void main(String[] args)
            throws InterruptedException {

        int userCount = 100;

        Hall hall = new Hall(10, 10);

        BookingService bookingService =
                new BookingService(hall, 60);

        Thread[] threads = new Thread[userCount];

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < userCount; i++) {
            final int userNumber = i;

            threads[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    int row = userNumber / 10 + 1;
                    int seat = userNumber % 10 + 1;

                    bookingService.createBooking(
                            "Пользователь" + userNumber,
                            row,
                            seat,
                            1
                    );
                }
            });

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        long endTime = System.currentTimeMillis();

        System.out.println();
        System.out.println("====== РЕЗУЛЬТАТЫ ПРОВЕРКИ ======");
        System.out.println(
                "Количество пользователей: " + userCount
        );
        System.out.println(
                "Время выполнения: " + (endTime - startTime) + " мс"
        );

        bookingService.displayStatistics();

        System.out.println("=================================");

        testSingleSeat();
    }

    public static void testSingleSeat()
            throws InterruptedException {

        Hall hall = new Hall(10, 10);

        BookingService bookingService =
                new BookingService(hall, 60);

        Thread[] threads = new Thread[20];

        for (int i = 0; i < threads.length; i++) {
            final int userNumber = i;

            threads[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    bookingService.createBooking(
                            "Пользователь" + userNumber,
                            1,
                            1,
                            1
                    );
                }
            });

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println();
        System.out.println("====== 20 ПОЛЬЗОВАТЕЛЕЙ НА ОДНО МЕСТО ======");

        bookingService.displayStatistics();
    }
}
