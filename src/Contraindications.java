import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Contraindications {
        private String medName;
        private String contraindicatedMedName;
    private static final SimpleDateFormat DATE_TIME_FORMATTER = new SimpleDateFormat("dd-MM-yyyy");

        public Contraindications(String medicine, String contraindicatedMedicine) {
            medName = medicine;
            contraindicatedMedName = contraindicatedMedicine;
        }

        public String getMedName() {
            return medName;
        }

        public String getContraindicatedMedName() {
            return contraindicatedMedName;
        }

        public String contraindicatedMeds() {
            return medName + ", " + contraindicatedMedName;
        }

        public String toString() {
            return "Medicine Name: " + medName + "Contraindicated Drug: " + contraindicatedMedName;
        }



        private static int differenceInDays (Date date1, Date date2) {
            return (int) (TimeUnit.DAYS.convert(Math.abs(date2.getTime() - date1.getTime()), TimeUnit.MILLISECONDS));
        }

        public long getTime() {
            LocalDate date = LocalDate.of(1970, 01, 01);
            Instant millisDate = date.atStartOfDay(ZoneOffset.UTC).toInstant();
            long millisSinceDate = Instant.now().toEpochMilli() - millisDate.toEpochMilli();
            return millisSinceDate;
        }
    private String medName;
    private String contraindicatedMedName;

    public Contraindications(String medicine, String contraindicatedMedicine) {
        medName = medicine;
        contraindicatedMedName = contraindicatedMedicine;
    }

    public String getMedName() {
        return medName;
    }

    public String getContraindicatedMedName() {
        return contraindicatedMedName;
    }

    public String contraindicatedMeds() {
        return medName + ", " + contraindicatedMedName;
    }

    public String toString() {
        return "Medicine Name: " + medName + "Contraindicated Drug: " + contraindicatedMedName;
    }
}
