import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    // Step 6: Five required tests

    @Test
    void constructor_setsNameCorrectly() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void constructor_setsPhoneCorrectly() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void getName_returnsExactString_notTransformed() {
        Contact grace = new Contact("Grace Hopper", "555-0000");
        assertEquals("Grace Hopper", grace.getName());
    }

    @Test
    void toString_containsName() {
        assertTrue(contact.toString().contains("Ada Lovelace"));
    }

    @Test
    void toString_containsPhone() {
        assertTrue(contact.toString().contains("+1 617 555 0101"));
    }

    // Step 7: Two additional tests

    @Test
    void getPhone_returnsSeparateNumbers_whenContactsShareName() {
        Contact other = new Contact("Ada Lovelace", "555-0199");

        assertEquals("+1 617 555 0101", contact.getPhone());
        assertEquals("555-0199", other.getPhone());
    }

    @Test
    void toString_preservesLeadingZerosAndSeparator_whenPhoneStartsWithZero() {
        Contact local = new Contact("Sam Lee", "001-2345");

        assertEquals("Sam Lee | 001-2345", local.toString());
    }
}