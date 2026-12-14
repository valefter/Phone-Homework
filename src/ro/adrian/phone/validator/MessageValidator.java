package ro.adrian.phone.validator;

public class MessageValidator {

  public void validateMessage(String phoneNumber, String content) {
    if (phoneNumber == null || phoneNumber.isBlank()) {
      throw new IllegalArgumentException("A phone number must be provided");
    }

    if (content == null || content.isBlank()) {
      throw new IllegalArgumentException("A content must be provided");
    }
  }
}
