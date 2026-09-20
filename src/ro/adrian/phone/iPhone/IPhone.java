package ro.adrian.phone.iPhone;

import ro.adrian.phone.Phone;

public abstract class IPhone extends Phone {

  public IPhone(int batteryLife, String color, String material, String IMEI) {
    super(batteryLife, color, material, IMEI);
  }
}
