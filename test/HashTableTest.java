import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashTableTest {
    @Test
    void testAdd() {
        HashTable table = new HashTable(2003);
        Contraindications contr = new Contraindications("alpadax");
        assertTrue(table.add(contr));
    }
    @Test
    void testFind() {
        HashTable table = new HashTable(2003);
        Contraindications contr = new Contraindications("paralax");
        table.add(contr);
        assertSame(contr, table.find("paralax"));
    }
    @Test
    void testFindMissingMedicine() {
        HashTable table = new HashTable(2003);
        assertNull(table.find("heptadrine"));
    }
    @Test
    void testDuplicateMedicine() {
        HashTable table = new HashTable(2003);
        table.add(new Contraindications("alphadril"));
        assertFalse(table.add(new Contraindications("alphadril")));
    }


    @Test
    void testCollision() {
        HashTable table = new HashTable(2);
        Contraindications c1 = new Contraindications("a");
        Contraindications c2 = new Contraindications("c");
        assertTrue(table.add(c1));
        assertTrue(table.add(c2));
        assertSame(c1, table.find("a"));
        assertSame(c2, table.find("c"));
        assertEquals(1, table.getCollisions());
    }

    @Test
    void testResetCollisions() {
        HashTable table = new HashTable(2);
        table.add(new Contraindications("a"));
        table.add(new Contraindications("c"));
        assertEquals(1, table.getCollisions());
        table.resetCollisions();
        assertEquals(0, table.getCollisions());
    }

    @Test
    void testEmptyHashCode() {
        HashTable table = new HashTable(2003);
        assertEquals(0L, table.hashCode(""));
        assertEquals(0L, table.hashCode2(""));
    }

    @Test
    void testFullTable() {
        HashTable table = new HashTable(1);
        assertTrue(table.add(new Contraindications("alphadril")));
        assertFalse(table.add(new Contraindications("heptadrine")));
        assertNull(table.find("heptadrine"));
    }

    @Test
    void testFirstHashFunction() {
        HashTable table = new HashTable(2003, true);
        assertEquals(0x656E657A61616163L, table.hashCode("carbamazepine"));
    }

    @Test
    void testSecondHashFunction() {
        HashTable table = new HashTable(2003, false);
        Contraindications contr = new Contraindications("alphadril");
        assertTrue(table.add(contr));
        assertSame(contr, table.find("alphadril"));
    }

}