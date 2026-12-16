public class Hall {

    private Seat[][] seats;

    public Hall(int rowCount, int seatsPerRow) {
        seats = new Seat[rowCount][seatsPerRow];

        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < seatsPerRow; j++) {
                seats[i][j] = new Seat(i + 1, j + 1);
            }
        }
    }

    public Seat getSeat(int row, int number) {
        if (row < 1) {
            return null;
        }

        if (row > seats.length) {
            return null;
        }

        if (number < 1) {
            return null;
        }

        if (number > seats[0].length) {
            return null;
        }

        return seats[row - 1][number - 1];
    }

    public int getRowCount() {
        return seats.length;
    }

    public int getSeatsPerRow() {
        return seats[0].length;
    }

    public void displayHall() {
        System.out.println();
        System.out.println("========== ЗРИТЕЛЬНЫЙ ЗАЛ ==========");
        System.out.println("                 ЭКРАН");

        for (int i = 0; i < seats.length; i++) {
            System.out.print("Ряд " + (i + 1) + ": ");

            for (int j = 0; j < seats[i].length; j++) {
                String status = seats[i][j].getStatus();

                if (status.equals("Свободно")) {
                    System.out.print("[ ] ");
                }

                if (status.equals("Забронировано")) {
                    System.out.print("[Б] ");
                }

                if (status.equals("Продано")) {
                    System.out.print("[П] ");
                }
            }

            System.out.println();
        }

        System.out.println("====================================");
    }
}
