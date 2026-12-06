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

    public void shto(int dita, int fillimi, int mbarimi, String emri) {
        if (dita < 0 || dita > 6 || fillimi < 0 || mbarimi > 24 || fillimi >= mbarimi) {
            throw new IllegalArgumentException("Dite ose ore e pavlefshme.");
        }
        for (Aktivitet a : aktivitetet) {
            if (a.dita == dita && fillimi < a.mbarimi && a.fillimi < mbarimi) {
                throw new IllegalArgumentException("Mbivendosje me: " + a.emri);
            }
        }
        aktivitetet.add(new Aktivitet(dita, fillimi, mbarimi, emri));
    }

    public void shfaqJaven() {
        for (int d = 0; d < DITET.length; d++) {
            System.out.println("\n--- " + DITET[d] + " ---");
            final int dita = d;
            aktivitetet.stream()
                    .filter(a -> a.dita == dita)
                    .sorted((x, y) -> x.fillimi - y.fillimi)
                    .forEach(a -> System.out.printf("%02d:00 - %02d:00  %s%n",
                            a.fillimi, a.mbarimi, a.emri));
        }
    }

    public int totali(String emri) {
        int ore = 0;
        for (Aktivitet a : aktivitetet) {
            if (a.emri.equalsIgnoreCase(emri)) {
                ore += a.mbarimi - a.fillimi;
            }
        }
        return ore;
    }

    public static void main(String[] args) {
        OrariJavor orari = new OrariJavor();

        for (int d = 0; d < 5; d++) {
            orari.shto(d, 8, 14, "Mesimi");
            orari.shto(d, 14, 16, "Pushimi");
            orari.shto(d, 16, 18, "Detyrat");
            orari.shto(d, 18, 20, "Argetimi");
        }
        orari.shto(5, 10, 12, "Sporti");
        orari.shto(5, 14, 18, "Argetimi");
        orari.shto(6, 10, 14, "Pushimi");
        orari.shto(6, 17, 19, "Mesimi");

        orari.shfaqJaven();

        System.out.println("\n--- Totali javor ---");
        for (String emri : new String[]{"Mesimi", "Detyrat", "Pushimi", "Argetimi", "Sporti"}) {
            System.out.println(emri + ": " + orari.totali(emri) + " ore");
        }
    }
}

