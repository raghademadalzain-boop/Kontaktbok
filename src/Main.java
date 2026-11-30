import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public void main(String[] args) {

        ArrayList<Contact> contacts = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        int choice = 0;
        while (choice != 3) {
            IO.println("---Kontaktbok---");
            IO.println("1. Lägg till kontakt");
            IO.println("2. Visa alla kontakter");
            IO.println("3. Avsluta");

            IO.println("Välj: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addContact(scanner, contacts);
            }
        }
    }

    public void addContact(Scanner scanner, ArrayList<Contact> contacts) {
         IO.println("Ange namn: ");
         String name = scanner.nextLine();

         IO.println("Ange e-post: ");
         String email = scanner.nextLine();

         IO.println("Ange telephonnummer: ");
         String phone = scanner.nextLine();

         Contact contact = new Contact(name, email, phone);

         contacts.add(contact);

         IO.println("Kontakten har lagts till!");
    }
}
