package ro.adrian.phone.validator;

public class CallValidator {

  public void validateCall(String phoneNumber) {
    if (phoneNumber == null || phoneNumber.isBlank()) {
      throw new IllegalArgumentException("A phone number must be provided");
    }
  }
}
