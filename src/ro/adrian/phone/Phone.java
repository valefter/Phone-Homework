package ro.adrian.phone;

import java.util.ArrayList;
import java.util.List;

public abstract class Phone {

  protected final int batteryLife;
  protected String color;
  protected String material;
  protected final String IMEI;

  private final List<Contact> contacts;
  private final List<Message> messages;
  private final List<Call> calls;
  private int currentBattery;

  public Phone(int batteryLife, String color, String material, String IMEI) {
    this.batteryLife = batteryLife;
    this.color = color;
    this.material = material;
    this.IMEI = IMEI;
    contacts = new ArrayList<>();
    messages = new ArrayList<>();
    calls = new ArrayList<>();
    currentBattery = batteryLife;
  }

  public int getBatteryLife() {
    return batteryLife;
  }

  public String getColor() {
    return color;
  }

  public String getMaterial() {
    return material;
  }

  public String getIMEI() {
    return IMEI;
  }

  public void setColor(String color) {
    this.color = color;
  }

  public void setMaterial(String material) {
    this.material = material;
  }

  public int getCurrentBattery() {
    return currentBattery;
  }

  public void addContact(
      String contactIndex, String phoneNumber, String firstName, String lastName) {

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

  public void sendMessage(String phoneNumber, String content) {
    if (currentBattery < 1) {
      System.out.println("Battery low! You can't send messages!");
      return;
    }

    if (content.length() > 500) {
      System.out.println("A message can have maximum 500 chars!");
      return;
    }
    Message message = new Message(phoneNumber, content);
    messages.add(message);
    currentBattery -= 1;
  }

  public void getMessages() {
    messages.forEach(System.out::println);
  }

  public void call(String phoneNumber) {
    if (currentBattery < 2) {
      System.out.println("Battery low! You can't call!");
      return;
    }

    Call call = new Call(phoneNumber);
    calls.add(call);
    currentBattery -= 2;
  }

  public void viewHistory() {
    if (calls.isEmpty()) {
      System.out.println("No calls in history!");
      return;
    }
    System.out.println("Call history:");
    calls.forEach(System.out::println);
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

  public void getFirstMessage(String phoneNumber) {
    for (Message m : messages) {
      if (m.getPhoneNumber().equals(phoneNumber)) {
        System.out.print("The first message is: ");
        System.out.println(m);
        return;
      }
    }
    System.out.println("No messages found for this phone number!");
  }

  public void getSecondMessage(String phoneNumber) {
    int counter = 0;
    for (Message m : messages) {
      if (m.getPhoneNumber().equals(phoneNumber)) {
        counter++;
        if (counter == 2) {
          System.out.print("The second message is: ");
          System.out.println(m);
          return;
        }
      }
    }
    System.out.println("No second message found for this phone number!");
  }
}
