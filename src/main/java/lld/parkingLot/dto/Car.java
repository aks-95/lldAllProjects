package lld.parkingLot.dto;

import java.util.Arrays;
import java.util.List;

public class Car implements Vehicle {
    String numberPlate;
    public Car(String numberPlate) {
        this.numberPlate = numberPlate;
    }
    @Override
    public int getNumberOfWheel() {
        return 4;
    }

    @Override
    public String getNumberPlate() {
        return this.numberPlate;
    }

    @Override
    public double perSecondChargeRates() {
        return 5;
    }

    @Override
    public List<SlotType> getPreferredSlots() {
        return Arrays.asList(SlotType.BIG,SlotType.MEDIUM);
    }
    @Override
    public String toString() {
        return "Car{" +
                "numberPlate='" + numberPlate + '\'' +
                '}';
    }
}
