package ro.adrian.phone;

public class Contact {

  private final String contactIndex;
  private String phoneNumber;
  private String firstName;
  private String lastName;

  public Contact(String contactIndex, String phoneNumber, String firstName, String lastName) {
    this.contactIndex = contactIndex;
    this.phoneNumber = phoneNumber;
    this.firstName = firstName;
    this.lastName = lastName;
  }

  public String getContactIndex() {
    return contactIndex;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  @Override
  public String toString() {
    return String.format(
        "Contact-> {contactIndex: %s, phoneNumber: %s, firstName: %s, lastName: %s}",
        contactIndex, phoneNumber, firstName, lastName);
  }
}
