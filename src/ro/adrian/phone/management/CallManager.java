package ro.adrian.phone.management;

import ro.adrian.phone.Call;
import ro.adrian.phone.validator.CallValidator;

import java.util.ArrayList;
import java.util.List;

public class CallManager {

  private final List<Call> calls;
  private final BatteryManager batteryManager;
  private final CallValidator callValidator;

  public CallManager(BatteryManager batteryManager, CallValidator callValidator) {
    this.calls = new ArrayList<>();
    this.callValidator = callValidator;
    this.batteryManager = batteryManager;
  }

  public void call(String phoneNumber) {
    callValidator.validateCall(phoneNumber);

    if (!batteryManager.hasBattery(2)) {
      System.out.println("Battery low! You can't call!");
      return;
    }

    Call call = new Call(phoneNumber);
    calls.add(call);
    batteryManager.consumeBattery(2);
  }

  public void viewHistory() {
    if (calls.isEmpty()) {
      System.out.println("No calls in history!");
      return;
    }
    System.out.println("Call history:");
    calls.forEach(System.out::println);
  }
}
