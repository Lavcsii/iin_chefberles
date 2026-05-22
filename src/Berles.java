import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Berles {

    int uid;
    int chefid;
    LocalDate startdate;
    LocalDate enddate;
    int dailyRate;
    String name;
    String cuisine;

    public Berles(String sor) {

        String[] adatok = sor.split(",");

        uid = Integer.parseInt(adatok[0]);
        chefid = Integer.parseInt(adatok[1]);
        startdate = javitDatum(adatok[2]);
        enddate = javitDatum(adatok[3]);
        dailyRate = Integer.parseInt(adatok[4]);
        name = adatok[5];
        cuisine = adatok[6];
    }

    public long getNapokSzama() {
        return ChronoUnit.DAYS.between(startdate, enddate) + 1;
    }

    public long getTotalPrice() {
        return getNapokSzama() * dailyRate;
    }

    private LocalDate javitDatum(String datum) {

    if (datum.equals("2025-02-29")) {
        datum = "2025-02-28";
    }

    return LocalDate.parse(datum);
    }
}
