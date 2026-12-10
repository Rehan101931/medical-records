import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {
    @Test
    void add() {
        BinarySearchTree tree = new BinarySearchTree();
        PatientID id = new PatientID(new Name("Ghidorra", "King"), new Date(1000));
        Patient pat = new Patient(id);
        tree.add(pat);
        assertSame(pat, tree.find(id));
    }
    @Test
    void find() {
        BinarySearchTree tree = new BinarySearchTree();
        PatientID id1 = new PatientID(new Name("Michael", "Glutton"), new Date(1437));
        PatientID id2 = new PatientID(new Name("Star", "Platinum"), new Date(2532));
        PatientID id3 = new PatientID(new Name("Swampert", "Mudkip"), new Date(33122));
        Patient p1 = new Patient(id1);
        Patient p2 = new Patient(id2);
        Patient p3 = new Patient(id3);
        tree.add(p1);
        tree.add(p2);
        tree.add(p3);
        assertSame(p1, tree.find(id1));
        assertSame(p2, tree.find(id2));
        assertSame(p3, tree.find(id3));
    }
    @Test
    void testEmptyTree() {
        BinarySearchTree tree = new BinarySearchTree();
        PatientID id = new PatientID(new Name("Boet", "Jaesh"), new Date(1000));
        assertNull(tree.find(id));
    }
    @Test
    void printTree() {
        BinarySearchTree tree = new BinarySearchTree();
        Patient p1 = new Patient(new PatientID(new Name("Satoru", "Gojo"), new Date(923)));
        Patient p2 = new Patient(new PatientID(new Name("Killer", "Queen"), new Date(2329)));
        Patient p3 = new Patient(new PatientID(new Name("Killua", "Zoldyk"), new Date(2830)));
        tree.add(p1);
        tree.add(p2);
        tree.add(p3);
        tree.printTree();
    }
    @Test
    void testPeek() {
        BinarySearchTree tree = new BinarySearchTree();
        Patient pat = new Patient(new PatientID(new Name("Killer", "Queen"), new Date(1000)));
        tree.add(pat);
        BinarySearchTree.Iterator iter = tree.new Iterator();
        assertSame(pat, iter.peek());
        assertSame(pat, iter.peek());
        assertSame(pat, iter.next());
        assertNull(iter.peek());
        assertNull(iter.next());
    }
    @Test
    void testEmptyTreeIterator() {
        BinarySearchTree tree = new BinarySearchTree();
        BinarySearchTree.Iterator iter = tree.new Iterator();
        assertNull(iter.peek());
        assertNull(iter.next());
    }
    @Test
    void testMultipleIterators() {
        BinarySearchTree tree = new BinarySearchTree();
        Patient p1 = new Patient(new PatientID(new Name("King", "Kong"), new Date(1000)));
        Patient p2 = new Patient(new PatientID(new Name("Ash", "Ketchum"), new Date(2000)));
        tree.add(p1);
        tree.add(p2);
        BinarySearchTree.Iterator iter1 = tree.new Iterator();
        BinarySearchTree.Iterator iter2 = tree.new Iterator();
        assertSame(p2, iter1.next());
        assertSame(p1, iter1.next());
        assertSame(p2, iter2.next());
        assertSame(p1, iter2.next());
        assertNull(iter1.next());
        assertNull(iter2.next());
    }
}