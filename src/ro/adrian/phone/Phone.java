package ro.adrian.phone;

import ro.adrian.phone.management.BatteryManager;
import ro.adrian.phone.management.CallManager;
import ro.adrian.phone.management.ContactManager;
import ro.adrian.phone.management.MessageManager;
import ro.adrian.phone.validator.CallValidator;
import ro.adrian.phone.validator.ContactValidator;
import ro.adrian.phone.validator.MessageValidator;

import java.util.Random;

public abstract class Phone {

  protected String color;
  protected String material;
  protected final String IMEI;

  private final ContactManager contactManager;
  private final BatteryManager batteryManager;
  private final MessageManager messageManager;
  private final CallManager callManager;

  public Phone(int batteryLife, String color, String material) {
    this.color = color;
    this.material = material;
    this.IMEI = generateIMEI();
    this.contactManager = new ContactManager(new ContactValidator());
    this.batteryManager = new BatteryManager(batteryLife);
    this.messageManager = new MessageManager(this.batteryManager, new MessageValidator());
    this.callManager = new CallManager(this.batteryManager, new CallValidator());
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

  private String generateIMEI() {
    Random random = new Random();
    StringBuilder imei = new StringBuilder();

    for (int i = 0; i < 15; i++) {
      imei.append(random.nextInt(10));
    }
    return imei.toString();
  }

  public void addContact(
      String contactIndex, String phoneNumber, String firstName, String lastName) {

    contactManager.addContact(contactIndex, phoneNumber, firstName, lastName);
  }

  public void getContacts() {
    contactManager.getContacts();
  }

  public void sendMessage(String phoneNumber, String content) {
    messageManager.sendMessage(phoneNumber, content);
  }

  public void getMessages() {
    messageManager.getMessages();
  }

  public void call(String phoneNumber) {
    callManager.call(phoneNumber);
  }

  public void viewHistory() {
    callManager.viewHistory();
  }

  public void getFirstContact() {
    contactManager.getFirstContact();
  }

  public void getLastContact() {
    contactManager.getLastContact();
  }

  public void getFirstMessage(String phoneNumber) {
    messageManager.getFirstMessage(phoneNumber);
  }

  public void getSecondMessage(String phoneNumber) {
    messageManager.getSecondMessage(phoneNumber);
  }
}
