public class Seat {

    private int row;
    private int number;
    private String status;

    public Seat(int row, int number) {
        this.row = row;
        this.number = number;
        this.status = "Свободно";
    }

    public int getRow() {
        return row;
    }

    public int getNumber() {
        return number;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAvailable() {
        if (status.equals("Свободно")) {
            return true;
        }

        return false;
    }
}
