package ro.adrian.phone.samsung;

import ro.adrian.phone.Phone;

public abstract class Samsung extends Phone {

  public Samsung(int batteryLife, String color, String material, String IMEI) {
    super(batteryLife, color, material, IMEI);
  }
}
