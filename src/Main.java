import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    ArrayList<Contact> contacts = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    private final Path file = Path.of("contacts.json");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private boolean running = true;

    void main() {
        loadContacts();

        while (running) {
            showMenu();
            int choice = readNumber("Val: ");
            handleOption(choice);
        }
    }

    private void showMenu() {
        IO.println("---Kontaktbok---");
        IO.println("1. Lägg till kontakt");
        IO.println("2. Visa alla kontakter");
        IO.println("3. Visa en kontakt");
        IO.println("4. Redigera kontakt");
        IO.println("5. Ta bort kontakt");
        IO.println("6. Avsluta");
    }

    private String readText(String question) {
        IO.print(question);
        return scanner.nextLine().trim();
    }

    private int readNumber(String question) {
        while (true) {
            String input = readText(question);

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Skriv ett heltal!");
            }
        }
    }

    private void handleOption(int choice) {
        switch (choice) {
            case 1 -> {
                addContact();
                saveContacts();
            }
            case 2 -> showAllContacts();
            case 3 -> showContact();
            case 4 -> {
                editContact();
                saveContacts();
            }
            case 5 -> {
                deleteContacts();
                saveContacts();
            }
            case 6 -> {
                running = false;
                saveContacts();
                IO.println("Programmet avslutas.");
            }
            default -> IO.println("Ogiltigt val! Välj mellan 1 och 6.");
        }
    }

    // Lägg till kontakt

    private void addContact() {
        String name = readName();
        String email = readEmail(null, "Ange e-post: ", false);
        String phone = readPhone("Ange telefonnummer: ", false);

        Contact contact = new Contact(name, email, phone);
        contacts.add(contact);

        IO.println("Kontakten har lagts till!");
    }

    // Visa alla kontakter

    private void showAllContacts() {
        if (contacts.isEmpty()) {
            IO.println("Inga kontakter finns ännu.");
            return;
        }

        IO.println("Alla kontakter:");

        for (Contact contact : contacts) {
            printContact(contact);
        }
    }

    // Visa en kontakt

    private void showContact() {
        if (contacts.isEmpty()) {
            IO.println("Inga kontakter finns ännu.");
            return;
        }

        String name = readText("Ange namnet på kontakten: ");

        Contact contact = findContact(name);

        if (contact == null) {
            IO.println("Kontakten hittades inte.");
            return;
        }

        printContact(contact);
    }

    // Redigera kontakt

    private void editContact() {
        if (contacts.isEmpty()) {
            IO.println("Inga kontakter finns ännu.");
            return;
        }

        String name = readText("Ange namnet på kontakten du vill redigera: ");

        Contact contact = findContact(name);

        if (contact == null) {
            IO.println("Kontakten hittades inte.");
            return;
        }

        IO.println("Ny information (lämna tomt för att behålla): ");

        String newName = readName(
                "Nytt namn: ", true);

        if (!newName.isBlank()) {
            contact.setName(newName);
        }

        String newEmail = readEmail(
                contact, "Ny e-post: ", true);

        if (!newEmail.isBlank()) {
            contact.setEmail(newEmail);
        }

        String newPhone = readPhone(
                "Nytt telefonnummer: ", true);

        if (!newPhone.isBlank()) {
            contact.setPhone(newPhone);
        }

        IO.println("Kontakten har uppdaterats!");
    }

    // Ta bort kontakt

    private void deleteContacts() {
        if (contacts.isEmpty()) {
            IO.println("Inga kontakter finns ännu.");
            return;
        }

        String name = readText("Ange namnet på kontakten du vill ta bort: ");

        Contact contact = findContact(name);

        if (contact == null) {
            IO.println("Kontakten hittades inte.");
            return;
        }

        contacts.remove(contact);

        IO.println("Kontakten har tagits bort!");
    }

    // Hitta kontakt via namn

    private Contact findContact(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                return contact;
            }
        }

        return null;
    }

    // Hitta kontakt via e-post

    private Contact findContactByEmail(String email) {
        for (Contact contact : contacts) {
            if (contact.getEmail().equalsIgnoreCase(email)) {
                return contact;
            }
        }

        return null;
    }

    // Visa kontaktinformation

    private void printContact(Contact contact) {
        IO.println("Name: " + contact.getName());
        IO.println("Email: " + contact.getEmail());
        IO.println("Phone: " + contact.getPhone());
        IO.println("---------------------");
    }

    // Läs in och kontrollera namn

    private String readName() {
        return readName("Ange namn: ", false);
    }

    private String readName(String question, boolean allowBlank) {
        while (true) {
            String name = readText(question);

            if (allowBlank && name.isBlank()) {
                return name;
            }

            String error = Contact.validateName(name);

            if (error == null) {
                return name;
            }

            IO.println(error);
        }
    }

    // Läs in och kontrollera e-postadress

    private String readEmail(Contact ignoredContact, String question, boolean allowBlank) {
        while (true) {
            String email = readText(question);

            if (allowBlank && email.isBlank()) {
                return email;
            }

            String error = Contact.validateEmail(email);

            if (error != null) {
                IO.println(error);
            } else if (findContactByEmail(email) != null
                    && findContactByEmail(email) != ignoredContact) {
                IO.println("Det finns redan en kontakt med denna e-postadress.");
            } else {
                return email;
            }
        }
    }

    // Läs in och kontrollera telefonnummer

    private String readPhone(String question, boolean allowBlank) {
        while (true) {
            String phone = readText(question);

            if (allowBlank && phone.isBlank()) {
                return phone;
            }

            String error = Contact.validatePhone(phone);

            if (error == null) {
                return phone;
            }

            IO.println(error);
        }
    }

    // Spara kontakter till fil

    private void saveContacts() {
        try {
            String json = gson.toJson(contacts);
            Files.writeString(file, json);
        } catch (IOException e) {
            IO.println("Kunde inte spara kontakter: " + e.getMessage());
        }
    }

    // Läs in kontakter från fil

    private void loadContacts() {
        if (!Files.exists(file)) {
            return;
        }

        try {
            String json = Files.readString(file);
            Contact[] array = gson.fromJson(json, Contact[].class);

            if (array == null) {
                return;
            }

            for (Contact contact : array) {
                contacts.add(contact);
            }

            IO.println("Läste in " + contacts.size() + " kontakter.");

        } catch (IOException e) {
            IO.println("Kunde inte läsa filen: " + e.getMessage());

        } catch (JsonSyntaxException e) {
            IO.println("Filen har fel format och kunde inte läsas.");
        }
    }
}