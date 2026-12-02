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

           if (scanner.hasNextInt()) {
               choice = scanner.nextInt();
               scanner.nextLine();
           } else {
               IO.println("Ange en siffra.");
               scanner.nextLine();
               continue;
           }

            if (choice == 1) {
                addContact(scanner, contacts);
            }

            if (choice == 2) {
                if (contacts.isEmpty()) {
                    IO.println("Inga kontakter finns ännu.");
                } else {
                    for (Contact contact : contacts) {
                        IO.println("Name: " + contact.getName());
                        IO.println("Email: " + contact.getEmail());
                        IO.println("Phone: " + contact.getPhone());

                        IO.println("----------------");
                    }

                }
            }
            if (choice == 3) {
                IO.println("Programmet avslutas.");
            } else if (choice < 1 || choice > 3) {
                IO.println("Oiltigt val, försök igen!");
            }
        }
        scanner.close();
    }

    public void addContact(Scanner scanner, ArrayList<Contact> contacts) {
         IO.println("Ange namn: ");
         String name = scanner.nextLine();

         IO.println("Ange e-post: ");
         String email = scanner.nextLine();

         IO.println("Ange telephonnummer: ");
         String phone = scanner.nextLine();

         if (name.isBlank() || email.isBlank() || phone.isBlank()) {
             IO.println("Alla fält måste fyllas i");
             return;
         }

         Contact contact = new Contact(name, email, phone);

         contacts.add(contact);

         IO.println("Kontakten har lagts till!");
    }
}
