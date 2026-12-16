public class Seat {

    private int ряд;
    private int номер;
    private String состояние;

    public Seat(int ряд, int номер) {
        this.ряд = ряд;
        this.номер = номер;
        this.состояние = "Свободно";
    }

    public int получитьРяд() {
        return ряд;
    }

    public int получитьНомер() {
        return номер;
    }

    public String получитьСостояние() {
        return состояние;
    }

    public void изменитьСостояние(String состояние) {
        this.состояние = состояние;
    }

    public boolean свободно() {
        if (состояние.equals("Свободно")) {
            return true;
        }

        return false;
    }
}
