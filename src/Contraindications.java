public class Contraindications {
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
