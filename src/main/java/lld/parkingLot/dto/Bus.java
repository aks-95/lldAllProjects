package lld.parkingLot.dto;

import java.util.Arrays;
import java.util.List;

public class Bus implements Vechicle {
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
    public double hourlyChargeRates() {
        return 12;
    }

    @Override
    public List<SlotType> getPrefferedSlots() {
        return Arrays.asList(SlotType.BIG);
    }
}
