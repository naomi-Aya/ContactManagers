public class Main {

    public static void main(String[] args) {

        // Création du gestionnaire de contacts
        ContactManagers myContactsManager = new ContactManagers();

        // Contact 1
        Contact contact1 = new Contact();
        contact1.name = "noella";
        contact1.phoneNumber = "0544522012";
        myContactsManager.addContact(contact1);

        // Contact 2
        Contact contact2 = new Contact();
        contact2.name = "Brice";
        contact2.phoneNumber = "0797736350";
        myContactsManager.addContact(contact2);

        // Contact 3
        Contact contact3 = new Contact();
        contact3.name = "Carine";
        contact3.phoneNumber = "0122232550";
        myContactsManager.addContact(contact3);

        // Contact 4
        Contact contact4 = new Contact();
        contact4.name = "David";
        contact4.phoneNumber = "0100322336";
        myContactsManager.addContact(contact4);

        // Contact 5
        Contact contact5 = new Contact();
        contact5.name = "Emma";
        contact5.phoneNumber = "0555502001";
        myContactsManager.addContact(contact5);

        // Recherche d'un contact
        Contact result = myContactsManager.searchContact("Carine");

        // Affichage du numéro
        if (result != null) {
            System.out.println("Numéro de téléphone de "
                    + result.name + " : "
                    + result.phoneNumber);
        } else {
            System.out.println("Contact non trouvé.");
        }
    }
}
