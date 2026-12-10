import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PrescriptionListTest {
    @Test
    void testAdd() {
        PrescriptionList list = new PrescriptionList();
        Prescription pr = new Prescription("Medicine A", new Date(2003 - 1900, 0, 1), "10 mg", "Dr. Jerome");
        list.add(pr);
        list.inIt();
        assertSame(pr, list.next());
        assertNull(list.next());
    }
    @Test
    void testOrder() {
        PrescriptionList list = new PrescriptionList();
        Prescription pr1 = new Prescription("Medicine A", new Date(2021 - 1900, 0, 1), "10 mg", "Dr. Joe");
        Prescription pr2 = new Prescription("Medicine B", new Date(2026 - 1900, 0, 1), "20 mg", "Dr. Bart");
        Prescription pr3 = new Prescription("Medicine C", new Date(2025 - 1900, 0, 1), "15 mg", "Dr. Sukuna");
        list.add(pr1);
        list.add(pr2);
        list.add(pr3);
        list.inIt();
        assertSame(pr2, list.next());
        assertSame(pr3, list.next());
        assertSame(pr1, list.next());
        assertNull(list.next());
    }
    @Test
    void testEmptyList() {
        PrescriptionList list = new PrescriptionList();
        list.inIt();
        assertNull(list.next());
    }
    @Test
    void testInIt() {
        PrescriptionList list = new PrescriptionList();
        Prescription pr = new Prescription("Medicine A", new Date(2026 - 1900, 1, 1), "10 mg", "Dr. Jeff");
        list.add(pr);
        list.inIt();
        assertSame(pr, list.next());
        assertNull(list.next());
        list.inIt();
        assertSame(pr, list.next());
    }

    @Test
    void testSameDate() {
        PrescriptionList list = new PrescriptionList();
        Date date = new Date(2026 - 1900, 0, 1);
        Prescription pr1 = new Prescription("Medicine A", date, "11 mg", "Dr. Ichigoat");
        Prescription pr2 = new Prescription("Medicine B", date, "22 mg", "Dr. Uryu");
        list.add(pr1);
        list.add(pr2);
        list.inIt();
        assertSame(pr1, list.next());
        assertSame(pr2, list.next());
        assertNull(list.next());
    }

}