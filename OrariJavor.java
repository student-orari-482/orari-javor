import java.util.ArrayList;
import java.util.List;

public class OrariJavor {
    private static final String[] DITET = {"E Hene", "E Marte", "E Merkure",
            "E Enjte", "E Premte", "E Shtune", "E Diel"};

    private static class Aktivitet {
        int dita, fillimi, mbarimi;
        String emri;

        Aktivitet(int dita, int fillimi, int mbarimi, String emri) {
            this.dita = dita;
            this.fillimi = fillimi;
            this.mbarimi = mbarimi;
            this.emri = emri;
        }
    }

    private final List<Aktivitet> aktivitetet = new ArrayList<>();

    private static int neMinuta(String ora) {
        String[] pjeset = ora.split(":");
        return Integer.parseInt(pjeset[0]) * 60 + Integer.parseInt(pjeset[1]);
    }

    private static String neOre(int minuta) {
        return String.format("%02d:%02d", minuta / 60, minuta % 60);
    }

    public void shto(int dita, String fillimi, String mbarimi, String emri) {
        int f = neMinuta(fillimi);
        int m = neMinuta(mbarimi);
        if (dita < 0 || dita > 6 || f < 0 || m > 1440 || f >= m) {
            throw new IllegalArgumentException("Dite ose ore e pavlefshme.");
        }
        for (Aktivitet a : aktivitetet) {
            if (a.dita == dita && f < a.mbarimi && a.fillimi < m) {
                throw new IllegalArgumentException("Mbivendosje me: " + a.emri);
            }
        }
        aktivitetet.add(new Aktivitet(dita, f, m, emri));
    }

    public void shfaqJaven() {
        for (int d = 0; d < DITET.length; d++) {
            System.out.println("\n--- " + DITET[d] + " ---");
            final int dita = d;
            List<Aktivitet> ditaAkt = new ArrayList<>();
            for (Aktivitet a : aktivitetet) {
                if (a.dita == dita) {
                    ditaAkt.add(a);
                }
            }
            ditaAkt.sort((x, y) -> x.fillimi - y.fillimi);
            if (ditaAkt.isEmpty()) {
                System.out.println("Nuk ka aktivitete.");
            }
            for (Aktivitet a : ditaAkt) {
                System.out.println(neOre(a.fillimi) + " - " + neOre(a.mbarimi) + "  " + a.emri);
            }
        }
    }

    public double totali(String emri) {
        int minuta = 0;
        for (Aktivitet a : aktivitetet) {
            if (a.emri.equalsIgnoreCase(emri)) {
                minuta += a.mbarimi - a.fillimi;
            }
        }
        return minuta / 60.0;
    }

    public static void main(String[] args) {
        OrariJavor orari = new OrariJavor();

        orari.shto(0, "09:00", "10:30", "Mesimi");
        orari.shto(0, "11:15", "13:30", "Mesimi");
        orari.shto(0, "14:30", "16:00", "Mesimi");
        orari.shto(0, "16:00", "17:30", "Mesimi");

        orari.shto(1, "14:00", "15:30", "Mesimi");
        orari.shto(1, "15:30", "17:00", "Mesimi");
        orari.shto(1, "17:00", "18:30", "Mesimi");

        orari.shto(2, "12:00", "13:30", "Mesimi");
        orari.shto(2, "14:00", "15:30", "Mesimi");
        orari.shto(2, "18:00", "19:30", "Mesimi");

        orari.shto(3, "10:30", "12:00", "Mesimi");
        orari.shto(3, "13:00", "14:30", "Mesimi");

        orari.shfaqJaven();

        System.out.println("\nTotali i mesimit: " + orari.totali("Mesimi") + " ore");
    }
}
