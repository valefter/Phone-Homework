package ro.adrian.phone.management;

import ro.adrian.phone.Message;
import ro.adrian.phone.validator.MessageValidator;

import java.util.ArrayList;
import java.util.List;

public class MessageManager {

  private final List<Message> messages;
  private final MessageValidator messageValidator;
  private final BatteryManager batteryManager;

  public MessageManager(BatteryManager batteryManager, MessageValidator messageValidator) {
    this.messages = new ArrayList<>();
    this.messageValidator = messageValidator;
    this.batteryManager = batteryManager;
  }

  public void sendMessage(String phoneNumber, String content) {
    messageValidator.validateMessage(phoneNumber, content);

    if (!batteryManager.hasBattery(1)) {
      System.out.println("Battery low! You can't send messages!");
      return;
    }

    if (content.length() > 500) {
      System.out.println("A message can have maximum 500 chars!");
      return;
    }
    Message message = new Message(phoneNumber, content);
    messages.add(message);
    batteryManager.consumeBattery(1);
  }

  public void getMessages() {
    if (messages.isEmpty()) {
      System.out.println("The message list is empty");
      return;
    }
    messages.forEach(System.out::println);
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
