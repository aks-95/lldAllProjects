package lld.parkingLot.dto;

import java.util.Arrays;
import java.util.List;

public class MotorCycle implements Vechicle {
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
    public double hourlyChargeRates() {
        return 2;
    }

    @Override
    public List<SlotType> getPrefferedSlots() {
        return Arrays.asList(SlotType.SMALL);
    }
}
