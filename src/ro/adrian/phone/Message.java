package ro.adrian.phone;

public class Message {

  private final String phoneNumber;
  private final String content;

  public Message(String phoneNumber, String content) {
    this.phoneNumber = phoneNumber;
    this.content = content;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public String getContent() {
    return content;
  }

  @Override
  public String toString() {
    return String.format("Message -> {phoneNumber: %s, content: %s}", phoneNumber, content);
  }
}
