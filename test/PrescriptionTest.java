import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PrescriptionTest {
    @Test
    void testPrescription() {
        Date date = new Date(2026 - 1900, 11, 9);

        Prescription pr = new Prescription(
                "Medicine A", date, "10 mg", "Dr. Smith");

        assertEquals("Medicine A", pr.getMedicineName());
        assertEquals(date, pr.getDateIssued());
        assertEquals("10 mg", pr.getDosage());
        assertEquals("Dr. Smith", pr.getPrescriber());
    }
    @Test
    void testMakePrescription() {
        Prescription pr = Prescription.makePrescription(
                "Smith Maria, 1953-06-16, Medicine A, " + "2025-03-15, 10 mg, Dr. Jones");
        assertNotNull(pr);
        assertEquals("Medicine A", pr.getMedicineName());
        assertEquals(new Date(2025 - 1900, 2, 15),
                pr.getDateIssued());
        assertEquals("10 mg", pr.getDosage());
        assertEquals("Dr. Jones", pr.getPrescriber());
    }

    @Test
    void testInvalidDate() {
        Prescription pr = Prescription.makePrescription(
                "Smith Maria, 1953-06-16, Medicine A, " + "2025-02-30, 10 mg, Dr. Jones");
        assertNull(pr);
    }

    @Test
    void testMissingInformation() {
        Prescription pr = Prescription.makePrescription("Smith Maria, 1953-06-16, Medicine A");
        assertNull(pr);
    }

    @Test
    void testNullPrescription() {
        assertNull(Prescription.makePrescription(null));
    }
}