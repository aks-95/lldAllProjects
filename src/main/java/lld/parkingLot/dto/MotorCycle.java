package lld.parkingLot.dto;

import java.util.Arrays;
import java.util.List;

public class MotorCycle implements Vehicle {
    String numberPlate;
    public MotorCycle(String numberPlate) {
        this.numberPlate = numberPlate;
    }
    @Override
    public int getNumberOfWheel() {
        return 2;
    }

    @Override
    public String getNumberPlate() {
        return this.numberPlate;
    }

    @Override
    public double perSecondChargeRates() {
        return 2;
    }

    @Override
    public List<SlotType> getPreferredSlots() {
        return Arrays.asList(SlotType.SMALL);
    }
    @Override
    public String toString() {
        return "MotoCycle{" +
                "numberPlate='" + numberPlate + '\'' +
                '}';
    }
}
