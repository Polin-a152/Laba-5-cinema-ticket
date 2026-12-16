import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Hall hall = new Hall(5, 8);

        BookingService bookingService =
                new BookingService(hall, 30);

        Thread cancellationThread = new Thread(
                new CancelTask(bookingService)
        );

        cancellationThread.setDaemon(true);
        cancellationThread.start();

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("========== КИНОТЕАТР ==========");
            System.out.println("1. Показать зал");
            System.out.println("2. Забронировать места");
            System.out.println("3. Подтвердить оплату");
            System.out.println("4. Отменить бронирование");
            System.out.println("5. Показать бронирования");
            System.out.println("6. Показать статистику");
            System.out.println("7. Проверить одновременное бронирование");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = readNumber(scanner);

            if (choice == 1) {
                synchronized (bookingService) {
                    bookingService.cancelExpiredBookings();
                    hall.displayHall();
                }
            } else if (choice == 2) {
                System.out.print("Имя пользователя: ");
                String userName = scanner.nextLine().trim();

                System.out.print("Номер ряда: ");
                int row = readNumber(scanner);

                System.out.print("Первое место: ");
                int firstSeat = readNumber(scanner);

                System.out.print("Количество мест: ");
                int seatCount = readNumber(scanner);

                Booking booking = bookingService.createBooking(
                        userName,
                        row,
                        firstSeat,
                        seatCount
                );

                if (booking != null) {
                    System.out.println("Бронирование успешно создано.");
                    System.out.println(
                            "Номер брони: " + booking.getBookingId()
                    );
                    System.out.println("Время на оплату: 30 секунд.");
                } else {
                    System.out.println("Не удалось забронировать места.");
                }
            } else if (choice == 3) {
                System.out.print("Номер брони: ");
                int number = readNumber(scanner);

                boolean result = bookingService.confirmPayment(number);

                if (result) {
                    System.out.println("Оплата подтверждена.");
                } else {
                    System.out.println("Не удалось подтвердить оплату.");
                }
            } else if (choice == 4) {
                System.out.print("Номер брони: ");
                int number = readNumber(scanner);

                boolean result = bookingService.cancelBooking(number);

                if (result) {
                    System.out.println("Бронь отменена.");
                } else {
                    System.out.println("Бронь не найдена.");
                }
            } else if (choice == 5) {
                List<Booking> bookingList = bookingService.getBookings();

                System.out.println("Список бронирований:");

                for (Booking booking : bookingList) {
                    System.out.println("Номер: " + booking.getBookingId());
                    System.out.println("Пользователь: " + booking.getUserName());
                    System.out.println("Состояние: " + booking.getStatus());
                    System.out.println();
                }
            } else if (choice == 6) {
                bookingService.displayStatistics();
            } else if (choice == 7) {
                testConcurrentBooking(hall, bookingService);
            } else if (choice == 0) {
                running = false;
                System.out.println("Программа завершена.");
            } else {
                System.out.println("Неверный номер действия.");
            }
        }

        scanner.close();
    }

    public static int readNumber(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();

            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException exception) {
                System.out.print("Введите число: ");
            }
        }
    }

    public static void testConcurrentBooking(
            final Hall hall,
            final BookingService bookingService) {

        int availableRow = 0;
        int availableSeat = 0;

        synchronized (bookingService) {
            bookingService.cancelExpiredBookings();

            for (int i = 1; i <= hall.getRowCount(); i++) {
                for (int j = 1; j <= hall.getSeatsPerRow(); j++) {
                    if (availableRow == 0 && hall.getSeat(i, j).isAvailable()) {
                        availableRow = i;
                        availableSeat = j;
                    }
                }
            }
        }

        if (availableRow == 0) {
            System.out.println("Свободных мест нет.");
            return;
        }

        final int row = availableRow;
        final int seat = availableSeat;

        System.out.println(
                "Все пользователи бронируют ряд " + row  + ", место " + seat
        );

        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            final int userNumber = i + 1;

            threads[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    Booking booking = bookingService.createBooking(
                            "Пользователь" + userNumber,
                            row,
                            seat,
                            1
                    );

                    if (booking != null) {
                        System.out.println(
                                "Пользователь " + userNumber
                                + ": бронирование успешно."
                        );
                    } else {
                        System.out.println(
                                "Пользователь " + userNumber
                                + ": место занято."
                        );
                    }
                }
            });
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Проверка одновременного бронирования завершена.");
    }
}
