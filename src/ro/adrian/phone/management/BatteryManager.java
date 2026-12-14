package ro.adrian.phone.management;

public class BatteryManager {

  private final int batteryLife;
  private int currentBattery;

  public BatteryManager(int batteryLife) {
    if (batteryLife <= 0) {
      throw new IllegalArgumentException("Battery life must be positive!");
    }
    this.batteryLife = batteryLife;
    currentBattery = batteryLife;
  }

  public boolean hasBattery(int hours) {
    if (hours <= 0) {
      throw new IllegalArgumentException("Hours must be positive!");
    }

    return currentBattery >= hours;
  }

  public void consumeBattery(int hours) {
    if (hours <= 0) {
      throw new IllegalArgumentException("Hours must be positive!");
    }
    if (hasBattery(hours)) {
      currentBattery -= hours;
    }
  }

  public int getCurrentBattery() {
    return currentBattery;
  }

  public int getBatteryLife() {
    return batteryLife;
  }
}
