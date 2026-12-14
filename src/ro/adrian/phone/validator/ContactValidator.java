package ro.adrian.phone.validator;

public class ContactValidator {

  public void validateContact(
      String contactIndex, String phoneNumber, String firstName, String lastName) {
    if (contactIndex == null || contactIndex.isBlank()) {
      throw new IllegalArgumentException("A contact index must be provided");
    }

    if (phoneNumber == null || phoneNumber.isBlank()) {
      throw new IllegalArgumentException("A phone number must be provided");
    }

    if (firstName == null || firstName.isBlank()) {
      throw new IllegalArgumentException("A first name must be provided");
    }

    if (lastName == null || lastName.isBlank()) {
      throw new IllegalArgumentException("A last name must be provided");
    }
  }
}
