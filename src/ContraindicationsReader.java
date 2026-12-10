import java.util.Date;
public class ContraindicationsReader extends CSVReader{
    private HashTable table;

    public ContraindicationsReader(HashTable table) {
        this.table = table;
    }
    protected boolean processLine(String line) {
        String[] tokens = line.split(",");
        if (tokens.length != 2) {
            return true;
        }
        String medicine1 = tokens[0].trim().toLowerCase();
        String medicine2 = tokens[1].trim().toLowerCase();
        if (medicine1.isEmpty() || medicine2.isEmpty()) {
            return true;
        }
        if (!addInteraction(medicine1, medicine2)) {
            return false;
        }
        return addInteraction(medicine2, medicine1);
    }
    private boolean addInteraction(String medicine1,
                                   String medicine2) {
        Contraindications contr = table.find(medicine1);
        if (contr == null) {
            contr = new Contraindications(medicine1);
            if (!table.add(contr)) {
                return false;
            }
        }
        PrescriptionList list = contr.getContraindications();
        list.inIt();
        Prescription existing = list.next();
        while (existing != null) {
            if (existing.getMedicineName().equals(medicine2)) {
                return true;
            }
            existing = list.next();
        }
        Prescription pr = new Prescription(
                medicine2, new Date(0), "", "");
        contr.add(pr);
        return true;
    }
}
