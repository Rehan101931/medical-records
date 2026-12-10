import org.junit.jupiter.api.Test;

import java.util.Date;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class PatientTest {

    @Test
    void getIdentity() {
        Name nm = new Name("Joe", "Biden");
        Date dob = new Date(902);
        PatientID id = new PatientID(nm, dob);
        Patient patient = new Patient(id);
        assertEquals(id, patient.getIdentity());
    }
    @Test
    void testToString() {
        Name nm = new Name("Godzilla", "Ohnoooooo");
        Date dob = new Date(62);
        PatientID id = new PatientID(nm, dob);
        Patient patient = new Patient(id);
        assertEquals("identity: " + id.toString(), patient.toString());
    }
    @Test
    public void testToCSV() {
        Patient pat = Patient.makePatient("Greatsword John 1930-05-13 12345678-abcd-1234-abcd-123456789abc");
        assertNotNull(pat);
        assertEquals("greatsword, john, 05-13-1930, 12345678-abcd-1234-abcd-123456789abc", pat.toCSV());
    }
    @Test
    public void testMakePatient() {
        Patient pat = Patient.makePatient("Greatsword John 1930-05-13 92817362-h283-7291-adus-a7329h92839s");
        assertNotNull(pat);
        assertEquals("john greatsword",
                pat.getIdentity().getName().toString());
        assertEquals(new Date(1930 - 1900, 4, 13), pat.getIdentity().getDateOfBirth());
        assertEquals("92817362-h283-7291-adus-a7329h92839s",
                pat.getIdentity().getUUID());
    }
    @Test
    public void testInvalidDate() {
        Patient pat = Patient.makePatient("Greatsword John 1930-02-30 12345678-abcd-1234-abcd-123456789abc");
        assertNull(pat);
    }
    @Test
    void testPatientPrescriptionList() {
        PatientID id = new PatientID(new Name("Optimus", "Prime"), new Date(1950 - 1900, 0, 1));
        Patient pat = new Patient(id);
        assertNotNull(pat.getPrescriptionList());
        Prescription pr = new Prescription("Medicine A", new Date(2025 - 1900, 0, 1), "10 mg", "Dr. Unicorn");
        pat.getPrescriptionList().add(pr);
        pat.getPrescriptionList().inIt();
        assertSame(pr, pat.getPrescriptionList().next());
        assertNull(pat.getPrescriptionList().next());
    }
    @Test
    void testSeparatePrescriptionLists() {
        Patient p1 = new Patient(new PatientID(new Name("Jon", "Sith"), new Date(1259)));
        Patient p2 = new Patient(new PatientID(new Name("Bo", "Jons"), new Date(2241)));
        Prescription pr = new Prescription("Medicine A", new Date(2025 - 1900, 0, 1), "10 mg", "Dr. Jonesy");
        p1.getPrescriptionList().add(pr);
        p1.getPrescriptionList().inIt();
        p2.getPrescriptionList().inIt();
        assertSame(pr, p1.getPrescriptionList().next());
        assertNull(p2.getPrescriptionList().next());
    }
    @Test
    void testGetContraindications() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        reader.processLine("alphapril,oxydril");
        Patient pat = new Patient(new PatientID(new Name("Mica", "Moosers"), new Date(1000)));
        Prescription pr = new Prescription("alphapril", new Date(), "100", "Jones");
        pat.getPrescriptionList().add(pr);
        PrescriptionList result = pat.getContraindications(table);
        result.inIt();
        assertEquals("oxytine", result.next().getMedicineName());
        assertEquals("oxydril", result.next().getMedicineName());
        assertNull(result.next());
    }
    @Test
    void testIsContraindicated() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        Patient pat = new Patient(new PatientID(new Name("Michael", "Myers"), new Date(1000)));
        Prescription p1 = new Prescription("alphapril", new Date(), "100", "Jones");
        Prescription p2 = new Prescription("oxytine", new Date(), "50", "Jones");
        pat.getPrescriptionList().add(p1);
        assertTrue(pat.isContraindicated(p2, table));
    }
    @Test
    void testNoPrescriptions() {
        HashTable table = new HashTable(2003);
        Patient pat = new Patient(new PatientID(new Name("Mickey", "Mouse"), new Date(1000)));
        PrescriptionList result = pat.getContraindications(table);
        result.inIt();
        assertNull(result.next());
    }
    @Test
    void testNotContraindicated() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        Patient pat = new Patient(new PatientID(new Name("Michael", "Myers"), new Date(1000)));
        Prescription p1 = new Prescription("alphapril", new Date(), "100", "Jones");
        Prescription p2 = new Prescription("unknownmedicine", new Date(), "50", "Jones");
        pat.getPrescriptionList().add(p1);
        assertFalse(pat.isContraindicated(p2, table));
    }
    @Test
    void testExpiredPrescription() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        Patient pat = new Patient(new PatientID(new Name("Mic", "Mye"), new Date(1000)));
        Date oldDate = new Date(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(400));
        Prescription p1 = new Prescription("alphapril", oldDate, "100", "Jones");
        Prescription p2 = new Prescription("oxytine", new Date(), "50", "Jones");
        pat.getPrescriptionList().add(p1);
        assertFalse(pat.isContraindicated(p2, table));
    }
    @Test
    void testValidPrescription() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        Patient pat = new Patient(new PatientID(new Name("Mic", "Mye"), new Date(1000)));
        Date recentDate = new Date(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(30));
        Prescription p1 = new Prescription("alphapril", recentDate, "100", "Jones");
        Prescription p2 = new Prescription("oxytine", new Date(), "50", "Jones");
        pat.getPrescriptionList().add(p1);
        assertTrue(pat.isContraindicated(p2, table));
    }
    @Test
    void testDuplicateContraindications() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        reader.processLine("gammastat,oxytine");
        Patient pat = new Patient(new PatientID(new Name("Michael", "Myers"), new Date(1000)));
        Prescription p1 = new Prescription("alphapril", new Date(), "100", "Jones");
        Prescription p2 = new Prescription("gammastat", new Date(), "50", "Jones");
        pat.getPrescriptionList().add(p1);
        pat.getPrescriptionList().add(p2);
        PrescriptionList result = pat.getContraindications(table);
        result.inIt();
        assertEquals("oxytine", result.next().getMedicineName());
        assertNull(result.next());
    }
    @Test
    void testContraindicationsFromCSV() {
        HashTable table = new HashTable(2003);
        assertTrue(table.importContraindications("Contraindications.csv"));
        Patient pat = new Patient(new PatientID(new Name("Mic", "Mye"), new Date(1000)));
        Prescription p1 = new Prescription("alphapril", new Date(), "100", "Jones");
        Prescription p2 = new Prescription("oxytine", new Date(), "50", "Jones");
        Prescription p3 = new Prescription("floxastat", new Date(), "50", "Jones");
        pat.getPrescriptionList().add(p1);
        assertTrue(pat.isContraindicated(p2, table));
        assertTrue(pat.isContraindicated(p3, table));
    }
}