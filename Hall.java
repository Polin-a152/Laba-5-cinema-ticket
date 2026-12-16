public class Hall {

    private Seat[][] места;

    public Hall(int количествоРядов, int местВРяду) {
        места = new Seat[количествоРядов][местВРяду];

        for (int i = 0; i < количествоРядов; i++) {
            for (int j = 0; j < местВРяду; j++) {
                места[i][j] = new Seat(i + 1, j + 1);
            }
        }
    }

    public Seat получитьМесто(int ряд, int номер) {
        if (ряд < 1) {
            return null;
        }

        if (ряд > места.length) {
            return null;
        }

        if (номер < 1) {
            return null;
        }

        if (номер > места[0].length) {
            return null;
        }

        return места[ряд - 1][номер - 1];
    }

    public int получитьКоличествоРядов() {
        return места.length;
    }

    public int получитьМестВРяду() {
        return места[0].length;
    }

    public void показатьЗал() {
        System.out.println();
        System.out.println("========== ЗРИТЕЛЬНЫЙ ЗАЛ ==========");
        System.out.println("                 ЭКРАН");

        for (int i = 0; i < места.length; i++) {
            System.out.print("Ряд " + (i + 1) + ": ");

            for (int j = 0; j < места[i].length; j++) {
                String состояние = места[i][j].получитьСостояние();

                if (состояние.equals("Свободно")) {
                    System.out.print("[ ] ");
                }

                if (состояние.equals("Забронировано")) {
                    System.out.print("[Б] ");
                }

                if (состояние.equals("Продано")) {
                    System.out.print("[П] ");
                }
            }

            System.out.println();
        }

        System.out.println("====================================");
    }
}
