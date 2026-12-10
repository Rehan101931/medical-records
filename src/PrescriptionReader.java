import java.util.Date;
public class PrescriptionReader extends CSVReader {
        private PatientList list;
        public PrescriptionReader(PatientList list) {
            this.list = list;
        }
        protected boolean processLine(String line) {
            String[] tokens = line.split(",");
            if (tokens.length != 6) {
                return true;
            }
            String[] names = tokens[0].trim().split(" ");
            if (names.length != 2) {
                return true;
            }
            String last = names[0];
            String first = names[1];
            Date dob = PatientList.makeDate(tokens[1].trim());
            if (dob == null) {
                return true;
            }
            Name name = new Name(first, last);
            PatientID id = new PatientID(name, dob);
            Patient pat = list.find(id);
            if (pat != null) {
                Prescription pr = Prescription.makePrescription(line);

                if (pr != null) {
                    pat.getPrescriptionList().add(pr);
                }
            }
            return true;
        }
    }
