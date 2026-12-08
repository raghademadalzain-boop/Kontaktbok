import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Main<Gson> {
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

            handelOption(choice);
        }
        scanner.close();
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

    private int readNumber(String message) {
        IO.println(message);

        while (!scanner.hasNextInt()) {
            IO.println("Ange en siffra!");
            scanner.nextLine();
        }
        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

    private void handelOption(int choice) {

        switch (choice) {
            case 1:
                addContact();
                saveContacts();
                break;

            case 2:
                showAllContacts();
                break;

            case 3:
                showContact();
                break;

            case 4:
                editContact();
                saveContacts();
                break;

            case 5:
                deleteContacts();
                saveContacts();
                break;

            case 6:
                running = false;
                saveContacts();
                IO.println("Programmet avslutas.");
                break;

            default:
                IO.println("Oiltigt val! Välj mellan 1 0ch 6.");
        }
    }


    // Lägg till kontakt

    public void addContact() {

        String name = readName();
        String email = readEmail();
        String phone = readPhone();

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

        IO.println("Ange namnet på kontakten: ");
        String name = scanner.nextLine().trim();

        Contact contact = findContact(name);

        if (contact == null) {
            IO.println("Kontakten hittades inte.");
            return;
        }
        printContact(contact);
    }

    // Redigera kontakt

    public void editContact() {
        if (contacts.isEmpty()) {
            IO.println("Inga kontakter finns ännu.");
            return;
        }

        IO.println("Ange namnet på kontakten du vill redigera: ");
        String name = scanner.nextLine().trim();

        Contact contact = findContact(name);

        if (contact == null) {
            IO.println("Kontakten hittades inte.");
            return;
        }
        IO.println("Ny information(lämna tomt för att behålla): ");

        String newName = scanner.nextLine().trim();
        if (!newName.isBlank() && isValidName(newName)) {
            contact.setName(newName);
        }

        String newEmail = scanner.nextLine().trim();
        if (!newEmail.isBlank() && isValidName(newEmail)) {
            contact.setEmail(newEmail);
        }

        String newPhone = scanner.nextLine().trim();
        if (!newPhone.isBlank() && isValidName(newPhone)) {
            contact.setPhone(newPhone);
        }
    }

    // Ta bort kontakt

    private void deleteContacts() {
        if (contacts.isEmpty()) {
            IO.println("Inga kontakter finns ännu.");
            return;
        }

        IO.println("Ange namnet på kontakten du vill ta bort: ");
        String name = scanner.nextLine().trim();

        Contact contact = findContact(name);

        if (contact == null) {
            IO.println("Kontakten hittades inte.");
            return;
        }
        contacts.remove(contact);
        IO.println("Kontakten har tagits bort!");
    }

    // Hitta kontakt

    private Contact findContact(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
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

    // läs in och kontrollera namn

    private String readName() {
        IO.println("Ange namn: ");
        String name = scanner.nextLine().trim();

        while (!isValidName(name)) {
            IO.println("Ogiltigt namn! Använd endast bokstäver.");
            name = scanner.nextLine().trim();
        }
        return name;
    }

    private boolean isValidName(String name) {
        return !name.isBlank();
    }

    // Läs in och kontrollera e-postadress

    private String readEmail() {
        IO.println("Ange e-post: ");
        String email = scanner.nextLine().trim();

        while (!isValidEmail(email)) {
            IO.println("Ogiltigt e-postadress! Försök igen.");
            email = scanner.nextLine().trim();
        }
        return email;
    }

    private boolean isValidEmail(String email) {
        return !email.isBlank()
               && email.contains("@")
                && email.contains(".");
    }


    // Läs in och kontrollera telefonnummer

    private String readPhone() {
        IO.println("Ange telefonnummer: ");
        String phone = scanner.nextLine().trim();

        while (!isValidPhone(phone)) {
            IO.println("Ogiltigt telefonnummer! Försök igen.");
            phone = scanner.nextLine().trim();
        }

        return phone;
    }

    private boolean isValidPhone(String phone) {

        if (!phone.matches("\\+?[0-9][0-9 -]*")) {
            return false;
        }

        String digits = phone.replaceAll("[^0-9]", "");

        return digits.length() >= 7;
    }

    // spara kontakter till fil

    private void saveContacts() {
        try {
            String json = gson.toJson(contacts);
            Files.writeString(file, json);
        } catch (IOException e) {
            IO.println("Kunde inte spara kontakter: " + e.getMessage());
        }
    }

    // Läs in kontakter från fil

}
