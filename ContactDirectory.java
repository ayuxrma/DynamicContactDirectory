import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ContactDirectory {
    private ContactNode head;
    private int nextId = 1;

    public boolean addContact(String name, String phone, String category) {
        if (name == null || name.trim().isEmpty() || phone == null || phone.trim().isEmpty()) {
            System.out.println("Error: Name and phone number are required.");
            return false;
        }

        if (isDuplicatePhone(phone.trim())) {
            System.out.println("Error: A contact with this phone number already exists.");
            return false;
        }

        Contact contact = new Contact(nextId++, name, phone, category);
        ContactNode newNode = new ContactNode(contact);

        if (head == null) {
            head = newNode;
        } else {
            ContactNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        return true;
    }

    private boolean isDuplicatePhone(String phone) {
        ContactNode current = head;
        while (current != null) {
            if (current.data.getPhone().equalsIgnoreCase(phone)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("No contacts found in the directory.");
            return;
        }
        ContactNode current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void searchByKeyword(String keyword) {
        if (head == null) {
            System.out.println("Directory is empty.");
            return;
        }
        String query = keyword.trim().toLowerCase();
        boolean found = false;
        ContactNode current = head;

        while (current != null) {
            Contact c = current.data;
            if (c.getName().toLowerCase().contains(query)
                    || c.getPhone().toLowerCase().contains(query)
                    || c.getCategory().toLowerCase().contains(query)) {
                System.out.println(c);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("No matching contact found for: " + keyword);
        }
    }

    public boolean deleteById(int id) {
        if (head == null) {
            return false;
        }

        if (head.data.getId() == id) {
            head = head.next;
            return true;
        }

        ContactNode prev = head;
        ContactNode current = head.next;

        while (current != null) {
            if (current.data.getId() == id) {
                prev.next = current.next;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public void displaySortedByName() {
        if (head == null) {
            System.out.println("No contacts to sort.");
            return;
        }

        List<Contact> list = new ArrayList<>();
        ContactNode current = head;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }

        list.sort(Comparator.comparing(c -> c.getName().toLowerCase()));

        System.out.println("--- Contacts Sorted by Name (A-Z) ---");
        for (Contact c : list) {
            System.out.println(c);
        }
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            ContactNode current = head;
            while (current != null) {
                writer.write(current.data.toCsvLine());
                writer.newLine();
                current = current.next;
            }
            System.out.println("Contacts saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving contacts: " + e.getMessage());
        }
    }

    public void loadFromFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        int maxId = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                Contact c = Contact.fromCsvLine(line);
                if (c != null) {
                    ContactNode newNode = new ContactNode(c);
                    if (head == null) {
                        head = newNode;
                    } else {
                        ContactNode current = head;
                        while (current.next != null) {
                            current = current.next;
                        }
                        current.next = newNode;
                    }
                    if (c.getId() > maxId) {
                        maxId = c.getId();
                    }
                }
            }
            nextId = maxId + 1;
        } catch (IOException e) {
            System.out.println("Error loading contacts: " + e.getMessage());
        }
    }
}