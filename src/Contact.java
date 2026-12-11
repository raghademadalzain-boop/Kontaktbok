public class Contact {
     private String name;
     private String email;
     private String phone;

     public Contact(String name, String email, String phone) {
         this.name = name;
         this.email= email;
         this.phone= phone;
     }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;

    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public static String validateName(String name) {
        if (name.isBlank() || !name.matches("[\\p{L} ]+")) {
            return "Ogiltigt namn! Använd endast bokstäver.";
        }
        return null;
    }

    public static String validateEmail(String email) {
        if (email.isBlank() || !email.contains("@") || !email.contains(".")) {
            return "Ogiltig e-postadress!";
        }
        return null;
    }

    public static String validatePhone(String phone) {
        if (!phone.matches("\\+?[0-9][0-9 -]*")) {
            return "Ogiltigt telefonnummer!";
        }

        String digits = phone.replaceAll("[^0-9]", "");

        if (digits.length() < 7) {
            return "Telefonnumret måste innehålla minst 7 siffror.";
        }

        return null;
    }
}
