import java.util.List;

public class Booking {

    private int номерБрони;
    private String пользователь;
    private List<Seat> выбранныеМеста;
    private long времяОкончания;
    private String состояние;

    public Booking(
            int номерБрони,
            String пользователь,
            List<Seat> выбранныеМеста,
            long времяОкончания) {

        this.номерБрони = номерБрони;
        this.пользователь = пользователь;
        this.выбранныеМеста = выбранныеМеста;
        this.времяОкончания = времяОкончания;
        this.состояние = "Ожидает оплаты";
    }

    public int получитьНомерБрони() {
        return номерБрони;
    }

    public String получитьПользователя() {
        return пользователь;
    }

    public List<Seat> получитьВыбранныеМеста() {
        return выбранныеМеста;
    }

    public long получитьВремяОкончания() {
        return времяОкончания;
    }

    public String получитьСостояние() {
        return состояние;
    }

    public void изменитьСостояние(String состояние) {
        this.состояние = состояние;
    }
}
