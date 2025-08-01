package lld.parkingLot.dto;

import java.util.Arrays;
import java.util.List;

public class Car implements Vechicle {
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
    public double hourlyChargeRates() {
        return 5;
    }

    @Override
    public List<SlotType> getPrefferedSlots() {
        return Arrays.asList(SlotType.BIG,SlotType.MEDIUM);
    }
}
