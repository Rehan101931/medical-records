import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ContraindicationsTest {

    @Test
    void testGetMedicineName() {
        Contraindications contr = new Contraindications("alchemax");
        assertEquals("alchemax", contr.getMedicineName());
    }

    @Test
    void testAdd() {
        Contraindications contr = new Contraindications("alphadril");
        Prescription pr = new Prescription("heptadrine", new Date(0), "", "");
        contr.add(pr);
        PrescriptionList list = contr.getContraindications();
        list.inIt();
        assertSame(pr, list.next());
        assertNull(list.next());
    }

    @Test
    void testMultipleContraindications() {
        Contraindications contr = new Contraindications("alphadril");
        Prescription p1 = new Prescription("heptadrine", new Date(0), "", "");
        Prescription p2 = new Prescription("sucrodril", new Date(0), "", "");
        contr.add(p1);
        contr.add(p2);
        PrescriptionList list = contr.getContraindications();
        list.inIt();
        assertSame(p1, list.next());
        assertSame(p2, list.next());
        assertNull(list.next());
    }
}