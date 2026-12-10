import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PatientIDTest {

    @Test
    void testToString() {
        Name nm = new Name("Grease", "Lyons");
        Date dob = new Date(5);
        PatientID id = new PatientID(nm, dob);
        assertEquals("name: grease lyons dob: " + dob.toString() + " UUID: null", id.toString());
        System.out.println(id);
    }

    @Test
    void getName() {
        Name nm = new Name("Bob", "Cheddar");
        Date dob = new Date(0);

        PatientID id = new PatientID(nm, dob);

        assertEquals(nm, id.getName());
    }

    @Test
    void getDateOfBirth() {
        Name nm = new Name("Zarch", "Gobligook");
        Date dob = new Date(20);

        PatientID id = new PatientID(nm, dob);

        assertEquals(dob, id.getDateOfBirth());
    }

    @Test
    void match() {
        Name nm1 = new Name("Asta", "Staria");
        Name nm2 = new Name("Asta", "Staria");

        Date dob1 = new Date(30);
        Date dob2 = new Date(30);

        PatientID id1 = new PatientID(nm1, dob1);
        PatientID id2 = new PatientID(nm2, dob2);

        assertTrue(id1.match(id2));
    }

    @Test
    void isLessThan() {
        Name nm1 = new Name("Jimbob", "Grenich");
        Name nm2 = new Name("Dahistorius", "Lamystorius");

        Date dob1 = new Date(0);
        Date dob2 = new Date(1000);

        PatientID id1 = new PatientID(nm1, dob1);
        PatientID id2 = new PatientID(nm2, dob2);

        assertFalse(id1.isLessThan(id2));
    }
    @Test
    public void testUUID() {
        Name name = new Name("John", "Snow");
        Date dob = new Date(1943 - 1900, 3, 10);
        String uuid = "92817362-h283-7291-adus-a7329h92839s";

        PatientID id = new PatientID(name, dob, uuid);

        assertEquals(uuid, id.getUUID());
    }
    @Test
    public void testMatchWithUUID() {
        Name name = new Name("Jake", "Statefarm");
        Date dob = new Date(1923 - 1900, 1, 13);

        PatientID id1 = new PatientID(name, dob, "382");
        PatientID id2 = new PatientID(name, dob, "928");

        assertTrue(id1.match(id2));
    }
}