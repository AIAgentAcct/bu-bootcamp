import java.util.*;

public class ContactManager {
    public static void main(String[] args) {
        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts here 
        contacts.put("Grace Hopper",
                new Contact("Grace Hopper", "+1 617 555 0102"));
        contacts.put("Ada Lovelace",
                new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Katherine Johnson",
                new Contact("Katherine Johnson", "+1 617 555 0103"));
        contacts.put("Alan Turing",
                new Contact("Alan Turing", "+1 617 555 0104"));
        contacts.put("Dorothy Parker",
                new Contact("Dorothy Parker", "+1 617 555 0105"));

         // Step 5: look up a contact 
        System.out.println("Lookup: Ada Lovelace");
        printResult(contacts.get("Ada Lovelace"));

        System.out.println("\nLookup: Alex Smith");
        printResult(contacts.get("Alex Smith"));

        // Step 6: sort and print list
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("\n=== All Contacts ===");
        for (Contact contact : sorted) {
            System.out.println(contact);
        }
    }

    private static void printResult(Contact contact) {
        if (contact == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(contact);
        }
    }
}
