import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PatientTreeTest {

    @Test
    void testAddAndFind() {
        PatientTree tree = new PatientTree();
        PatientID id = new PatientID(new Name("God", "Zilla"), new Date(1000));
        Patient pat = new Patient(id);
        tree.add(pat);
        assertSame(pat, tree.find(id));
    }
    @Test
    void testIterator() {
        PatientTree tree = new PatientTree();
        Patient p1 = new Patient(new PatientID(new Name("Sonic", "Shadow"), new Date(1000)));
        Patient p2 = new Patient(new PatientID(new Name("Doctor", "Robotnik"), new Date(2000)));
        Patient p3 = new Patient(new PatientID(new Name("Spiderman", "Noir"), new Date(3000)));
        tree.add(p1);
        tree.add(p2);
        tree.add(p3);
        PatientTree.Iterator iter = tree.new Iterator();
        assertSame(p2, iter.peek());
        assertSame(p2, iter.next());
        assertSame(p1, iter.peek());
        assertSame(p1, iter.next());
        assertSame(p3, iter.peek());
        assertSame(p3, iter.next());
        assertNull(iter.peek());
        assertNull(iter.next());
    }
    @Test
    void testFindMissingPatient() {
        PatientTree tree = new PatientTree();
        Patient p1 = new Patient(new PatientID(new Name("jason", "Voorhees"), new Date(1000)));
        tree.add(p1);
        PatientID missingID = new PatientID(new Name("God", "Zilla"), new Date(2000));
        assertNull(tree.find(missingID));
    }
}