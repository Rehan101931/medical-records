public class PatientReader extends CSVReader {
    private PatientList list;

    public PatientReader(PatientList list) {
        this.list = list;
    }

    @Override
    protected boolean processLine(String line) {
        Patient pat = Patient.makePatient(line);

        if (pat != null) {
            return list.add_unsorted(pat);
        }

        return true;
    }
}
