package ro.adrian.phone.management;

import ro.adrian.phone.Contact;
import ro.adrian.phone.validator.ContactValidator;

import java.util.ArrayList;
import java.util.List;

public class ContactManager {

  private final List<Contact> contacts;
  private final ContactValidator contactValidator;

  public ContactManager(ContactValidator contactValidator) {
    this.contactValidator = contactValidator;
    this.contacts = new ArrayList<>();
  }

  public void addContact(
      String contactIndex, String phoneNumber, String firstName, String lastName) {

    contactValidator.validateContact(contactIndex, phoneNumber, firstName, lastName);

    Contact contact = new Contact(contactIndex, phoneNumber, firstName, lastName);
    contacts.add(contact);
  }

  public void getContacts() {
    if (contacts.isEmpty()) {
      System.out.println("No contacts available!");
      return;
    }
    System.out.println("Contacts:");
    contacts.forEach(System.out::println);
  }

  public void getFirstContact() {
    if (contacts.isEmpty()) {
      System.out.println("No contacts available!");
      return;
    }

    Contact firstContact = contacts.getFirst();
    System.out.print("The first contact is: ");
    System.out.println(firstContact);
  }

  public void getLastContact() {
    if (contacts.isEmpty()) {
      System.out.println("No contacts available!");
      return;
    }

    Contact lastContact = contacts.getLast();
    System.out.print("The last contact is: ");
    System.out.println(lastContact);
  }
}
