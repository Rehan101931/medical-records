import org.junit.jupiter.api.Test;

import java.util.Date;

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
        assertEquals("identity: name: godzilla ohnoooooo dob: " + dob.toString(), patient.toString());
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
}