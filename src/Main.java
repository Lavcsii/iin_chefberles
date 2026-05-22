import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Berles> berlesek = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("chef_berlesek_2025.csv"));

            br.readLine();

            String sor;

            while ((sor = br.readLine()) != null) {
                berlesek.add(new Berles(sor));
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Hiba a fájl beolvasásakor!");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("Adjon meg egy hónapot (1-12): ");
        int honap = sc.nextInt();

        long haviBevetel = 0;

        for (Berles b : berlesek) {

            if (b.startdate.getMonthValue() <= honap &&
                    b.enddate.getMonthValue() >= honap) {

                haviBevetel += b.getTotalPrice();
            }
        }

        System.out.println("A(z) " + honap +
                ". hónap bevétele: "
                + haviBevetel + " euró");

        long evesBevetel = 0;

        for (Berles b : berlesek) {
            evesBevetel += b.getTotalPrice();
        }

        System.out.println("A teljes 2025-es éves bevétel: "
                + evesBevetel + " euró");

        Berles legdragabb = berlesek.get(0);

        for (Berles b : berlesek) {

            if (b.getTotalPrice() >
                    legdragabb.getTotalPrice()) {

                legdragabb = b;
            }
        }

        System.out.println("A legdrágább bérlés "
                + legdragabb.name
                + " séftől volt, teljes ár: "
                + legdragabb.getTotalPrice()
                + " euró");

        Set<Integer> chefek = new HashSet<>();

        for (Berles b : berlesek) {
            chefek.add(b.chefid);
        }

        System.out.println("Összesen "
                + chefek.size()
                + " különböző séfet béreltek ki.");

        Map<String, Integer> chefDb =
                new HashMap<>();

        for (Berles b : berlesek) {

            chefDb.put(
                    b.name,
                    chefDb.getOrDefault(b.name, 0) + 1
            );
        }

        String legtobbszorBerelt = "";
        int maxDb = 0;

        for (Map.Entry<String, Integer> entry
                : chefDb.entrySet()) {

            if (entry.getValue() > maxDb) {

                maxDb = entry.getValue();
                legtobbszorBerelt = entry.getKey();
            }
        }

        System.out.println("A legtöbbször bérelt séf: "
                + legtobbszorBerelt
                + " (" + maxDb + " bérlés)");

        // 7. Konyhatípusok
        System.out.println("\nBérlések száma konyhatípusonként:");

        Map<String, Integer> cuisineDb =
                new HashMap<>();

        for (Berles b : berlesek) {

            cuisineDb.put(
                    b.cuisine,
                    cuisineDb.getOrDefault(b.cuisine, 0) + 1
            );
        }

        for (Map.Entry<String, Integer> entry
                : cuisineDb.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + ": "
                            + entry.getValue()
                            + " bérlés"
            );
        }

        double osszNap = 0;

        for (Berles b : berlesek) {
            osszNap += b.getNapokSzama();
        }

        double atlag = osszNap / berlesek.size();

        System.out.printf(
                "\nÁtlagos bérlési időtartam: %.2f nap%n",
                atlag
        );

        sc.close();
    }
}