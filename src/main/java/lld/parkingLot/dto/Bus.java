package lld.parkingLot.dto;

import java.util.Arrays;
import java.util.List;

public class Bus implements Vehicle {
    String numberPlate;
    public Bus(String numberPlate) {
        this.numberPlate = numberPlate;
    }
    @Override
    public int getNumberOfWheel() {
        return 6;
    }

    @Override
    public String getNumberPlate() {
        return this.numberPlate;
    }

    @Override
    public double perSecondChargeRates() {
        return 12;
    }

    @Override
    public List<SlotType> getPreferredSlots() {
        return Arrays.asList(SlotType.BIG);
    }

    @Override
    public String toString() {
        return "Bus{" +
                "numberPlate='" + numberPlate + '\'' +
                '}';
    }
}
