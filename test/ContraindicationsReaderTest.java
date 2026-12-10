import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContraindicationsReaderTest {
    @Test
    void testImportFromFile() {
        HashTable table = new HashTable(2003);
        assertTrue(table.importContraindications("Contraindications.csv"));
        assertNotNull(table.find("alphapril"));
        assertNotNull(table.find("oxytine"));
        assertNotNull(table.find("gammapone"));
        assertNotNull(table.find("gammazine"));
    }
    @Test
    void testBothDirections() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        PrescriptionList list1 = table.find("alphapril").getContraindications();
        list1.inIt();
        assertEquals("oxytine", list1.next().getMedicineName());
        PrescriptionList list2 = table.find("oxytine").getContraindications();
        list2.inIt();
        assertEquals("alphapril",
                list2.next().getMedicineName());
    }
    @Test
    void testMultipleInteractions() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,oxytine");
        reader.processLine("alphapril,oxydril");
        PrescriptionList list = table.find("alphapril").getContraindications();
        list.inIt();
        assertEquals("oxytine", list.next().getMedicineName());
        assertEquals("oxydril", list.next().getMedicineName());
        assertNull(list.next());
    }
    @Test
    void testDuplicateInteraction() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        reader.processLine("alphapril,floxastat");
        reader.processLine("alphapril,floxastat");
        reader.processLine("floxastat,alphapril");
        PrescriptionList list = table.find("alphapril").getContraindications();
        list.inIt();
        assertEquals("floxastat", list.next().getMedicineName());
        assertNull(list.next());
    }
    @Test
    void testInvalidLine() {
        HashTable table = new HashTable(2003);
        ContraindicationsReader reader = new ContraindicationsReader(table);
        assertTrue(reader.processLine("alphapril"));
        assertNull(table.find("alphapril"));
    }
    @Test
    void testMissingFile() {
        HashTable table = new HashTable(2003);
        assertFalse(table.importContraindications("missingfile.csv"));
    }

}