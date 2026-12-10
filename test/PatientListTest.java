import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PatientListTest {

    @Test
    void add() {
        PatientList list = new PatientList();
        Name n1 = new Name("King", "Kong");
        Name n2 = new Name("Killer", "Queen");
        PatientID id1 = new PatientID(n1, new Date(1381));
        PatientID id2 = new PatientID(n2, new Date(1827));
        Patient p1 = new Patient(id1);
        Patient p2 = new Patient(id2);
        assertTrue(list.add(p1));
        assertTrue(list.add(p2));
        assertSame(p1, list.find(id1));
        assertSame(p2, list.find(id2));
    }

    @Test
    void find() {
        PatientList list = new PatientList();
        Name n1 = new Name("Billy", "Banjo");
        Name n2 = new Name("John", "Smith");
        Name n3 = new Name("Sam", "Wilson");
        PatientID id1 = new PatientID(n1, new Date(1273));
        PatientID id2 = new PatientID(n2, new Date(1298));
        PatientID id3 = new PatientID(n3, new Date(1273));
        Patient p1 = new Patient(id1);
        Patient p2 = new Patient(id2);
        Patient p3 = new Patient(id3);
        list.add(p3);
        list.add(p1);
        list.add(p2);
        assertSame(p1, list.find(id1));
        assertSame(p2, list.find(id2));
        assertSame(p3, list.find(id3));
    }

    @Test
    void merge() {
        PatientList list1 = new PatientList();
        PatientList list2 = new PatientList();
        Name n1 = new Name("Crazy", "Diamond");
        Name n2 = new Name("God", "Zilla");
        Name n3 = new Name("Psyduck", "Gengar");
        Name n4 = new Name("Michael", "Myers");
        PatientID id1 = new PatientID(n1, new Date(1345));
        PatientID id2 = new PatientID(n2, new Date(1918));
        PatientID id3 = new PatientID(n3, new Date(2834));
        PatientID id4 = new PatientID(n4, new Date(3251));
        Patient p1 = new Patient(id1);
        Patient p2 = new Patient(id2);
        Patient p3 = new Patient(id3);
        Patient p4 = new Patient(id4);
        list1.add(p1);
        list1.add(p3);
        list2.add(p2);
        list2.add(p4);
        PatientList merged = list1.merge(list1, list2);
        PatientList.Iterator iter = merged.new Iterator();
        assertSame(p1, iter.NextIndex());
        assertSame(p2, iter.NextIndex());
        assertSame(p4, iter.NextIndex());
        assertSame(p3, iter.NextIndex());
        assertNull(iter.NextIndex());
    }
    @Test
    void findEmptyList() {
        PatientList list = new PatientList();

        PatientID id = new PatientID(
                new Name("Bobert", "Jarmes"),
                new Date(1000));

        assertNull(list.find(id));
    }
    @Test
    void mergeTwoPeopleWithSameName() {
        PatientList list1 = new PatientList();
        PatientList list2 = new PatientList();
        Name n1 = new Name("Crazy", "Diamond");
        Name n2 = new Name("Psyduck", "Gengar");
        Name n3 = new Name("Psyduck", "Gengar");
        Name n4 = new Name("Michael", "Myers");
        PatientID id1 = new PatientID(n1, new Date(1345));
        PatientID id2 = new PatientID(n2, new Date(1918));
        PatientID id3 = new PatientID(n3, new Date(2834));
        PatientID id4 = new PatientID(n4, new Date(3251));
        Patient p1 = new Patient(id1);
        Patient p2 = new Patient(id2);
        Patient p3 = new Patient(id3);
        Patient p4 = new Patient(id4);
        list1.add(p1);
        list1.add(p3);
        list2.add(p2);
        list2.add(p4);
        PatientList merged = list1.merge(list1, list2);
        PatientList.Iterator iter = merged.new Iterator();
        assertSame(p1, iter.NextIndex());
        assertSame(p4, iter.NextIndex());
        assertSame(p2, iter.NextIndex());
        assertSame(p3, iter.NextIndex());
        assertNull(iter.NextIndex());
    }
    @Test
    void findSomeoneNotInList() {
        PatientList list = new PatientList();
        Name n1 = new Name("Crazy", "Diamond");
        Name n2 = new Name("Psyduck", "Gengar");
        Name n3 = new Name("jerome", "Williams");
        PatientID id1 = new PatientID(n1, new Date(1345));
        PatientID id2 = new PatientID(n2, new Date(1918));
        PatientID notInList = new PatientID(n3, new Date(523));
        Patient p1 = new Patient(id1);
        Patient p2 = new Patient(id2);
        list.add(p1);
        list.add(p2);
        assertNull(list.find(notInList));
    }
    @Test
    public void testImportFromFile() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        PatientList.Iterator iter = list.new Iterator();
        int count = 0;
        while (iter.peek() != null) {
            iter.NextIndex();
            count++;
        }
        assertEquals(21, count);
    }
    @Test
    public void testMergeSort() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        PatientList.Iterator iter = list.new Iterator();
        assertEquals("barbara lee",
                iter.NextIndex().getIdentity().getName().toString());
        assertEquals("barbara schmidt",
                iter.NextIndex().getIdentity().getName().toString());
        assertEquals("diego garten",
                iter.NextIndex().getIdentity().getName().toString());
    }
    @Test
    public void testSameName() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        Name name = new Name("Kathleen", "DeAndre");
        PatientID id1 = new PatientID(name, new Date(1977 - 1900, 2, 16));
        PatientID id2 = new PatientID(name, new Date(1997 - 1900, 5, 14));
        Patient pat1 = list.find(id1);
        Patient pat2 = list.find(id2);
        assertNotNull(pat1);
        assertNotNull(pat2);
        assertNotEquals(pat1.getIdentity().getUUID(),
                pat2.getIdentity().getUUID());
    }
    @Test
    public void testFindImportedPatient() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        Name name = new Name("Maria", "Smith");
        Date dob = new Date(1953 - 1900, 5, 16);
        PatientID id = new PatientID(name, dob);
        Patient pat = list.find(id);
        assertNotNull(pat);
        assertEquals("35436495-e349-4830-bbeb-f321c4c9bfb5",
                pat.getIdentity().getUUID());
    }
    @Test
    public void testSaveAndImport() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        assertTrue(list.saveToFile("savedPatients.csv"));
        PatientList imported = new PatientList();
        assertTrue(imported.importFromFile("savedPatients.csv"));
        PatientList.Iterator iter1 = list.new Iterator();
        PatientList.Iterator iter2 = imported.new Iterator();
        int count = 0;
        while (iter1.peek() != null) {
            assertNotNull(iter2.peek());

            assertEquals(iter1.NextIndex().toCSV(),
                    iter2.NextIndex().toCSV());
            count++;
        }
        assertNull(iter2.peek());
        assertEquals(21, count);
    }
    @Test
    public void testEmptyList() {
        PatientList list = new PatientList();
        assertTrue(list.saveToFile("emptyPatients.csv"));
        PatientList imported = new PatientList();
        assertTrue(imported.importFromFile("emptyPatients.csv"));
        PatientList.Iterator iter = imported.new Iterator();
        assertNull(iter.NextIndex());
    }
    @Test
    public void testMissingFile() {
        PatientList list = new PatientList();

        assertFalse(list.importFromFile("nonexistent.csv"));
    }
    @Test
    public void testImportExistingList() {
        PatientList list = new PatientList();
        Patient pat = Patient.makePatient("Greatsword John 1930-05-13 12345678-abcd-1234-abcd-123456789abc");
        assertNotNull(pat);
        assertTrue(list.add(pat));
        assertTrue(list.importFromFile("patients.csv"));
        assertNotNull(list.find(pat.getIdentity()));
        PatientList.Iterator iter = list.new Iterator();
        int count = 0;
        while (iter.peek() != null) {
            iter.NextIndex();
            count++;
        }
        assertEquals(22, count);
    }
    @Test
    void testImportPrescriptions() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        assertTrue(list.importPrescriptions("prescriptions.csv"));
        PatientID id = new PatientID(new Name("Maria", "Smith"), new Date(1953 - 1900, 5, 16));
        Patient pat = list.find(id);
        assertNotNull(pat);
        PrescriptionList prescriptions = pat.getPrescriptionList();
        prescriptions.inIt();
        assertEquals("heptapone", prescriptions.next().getMedicineName());
        assertEquals("phytochlor", prescriptions.next().getMedicineName());
        assertEquals("heptastat", prescriptions.next().getMedicineName());
        assertNull(prescriptions.next());
    }
    @Test
    void testPrescriptionOrder() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        assertTrue(list.importPrescriptions("prescriptions.csv"));
        PatientID id = new PatientID(new Name("Marcel", "Garten"), new Date(1985 - 1900, 2, 15));
        Patient pat = list.find(id);
        assertNotNull(pat);
        PrescriptionList prescriptions = pat.getPrescriptionList();
        prescriptions.inIt();
        assertEquals("heptadrine", prescriptions.next().getMedicineName());
        assertEquals("alphadril", prescriptions.next().getMedicineName());
        assertEquals("sucrodril", prescriptions.next().getMedicineName());
        assertEquals("floxastat", prescriptions.next().getMedicineName());
        assertEquals("sucrozine", prescriptions.next().getMedicineName());
        assertNull(prescriptions.next());
    }
    @Test
    void testSamePatientNamePrescriptions() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        assertTrue(list.importPrescriptions("prescriptions.csv"));
        Name name = new Name("Kathleen", "DeAndre");
        PatientID id1 = new PatientID(name, new Date(1997 - 1900, 5, 14));
        PatientID id2 = new PatientID(name, new Date(1977 - 1900, 2, 16));
        Patient pat1 = list.find(id1);
        Patient pat2 = list.find(id2);
        assertNotNull(pat1);
        assertNotNull(pat2);
        pat1.getPrescriptionList().inIt();
        pat2.getPrescriptionList().inIt();
        assertEquals("hexadril", pat1.getPrescriptionList().next().getMedicineName());
        assertEquals("benzozine", pat1.getPrescriptionList().next().getMedicineName());
        assertEquals("chlorasome", pat1.getPrescriptionList().next().getMedicineName());
        assertEquals("diadrosome", pat1.getPrescriptionList().next().getMedicineName());
        assertNull(pat1.getPrescriptionList().next());
        assertNull(pat2.getPrescriptionList().next());
    }
    @Test
    void testTotalPrescriptions() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        assertTrue(list.importPrescriptions("prescriptions.csv"));
        PatientList.Iterator iter = list.new Iterator();
        int count = 0;
        while (iter.peek() != null) {
            Patient pat = iter.NextIndex();
            PrescriptionList prescriptions = pat.getPrescriptionList();
            prescriptions.inIt();
            while (prescriptions.next() != null) {
                count++;
            }
        }
        assertEquals(16, count);
    }
    @Test
    void testMultiplePrescriptionFiles() {
        PatientList list = new PatientList();
        assertTrue(list.importFromFile("patients.csv"));
        assertTrue(list.importPrescriptions("prescriptions.csv"));
        assertTrue(list.importPrescriptions("prescriptions2.csv"));
        PatientID id = new PatientID(new Name("Maria", "Smith"), new Date(1953 - 1900, 5, 16));
        Patient pat = list.find(id);
        assertNotNull(pat);
        PrescriptionList prescriptions = pat.getPrescriptionList();
        prescriptions.inIt();
        assertEquals("testmed", prescriptions.next().getMedicineName());
        assertEquals("heptapone", prescriptions.next().getMedicineName());
        assertEquals("phytochlor", prescriptions.next().getMedicineName());
        assertEquals("testmed2", prescriptions.next().getMedicineName());
        assertEquals("heptastat", prescriptions.next().getMedicineName());
        assertNull(prescriptions.next());
    }
    @Test
    void testMissingPrescriptionFile() {
        PatientList list = new PatientList();
        assertFalse(list.importPrescriptions("nonexistent.csv"));
    }
}