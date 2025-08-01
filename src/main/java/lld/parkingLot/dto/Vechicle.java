package lld.parkingLot.dto;

import java.util.List;

public interface Vechicle {
    int getNumberOfWheel();
    String getNumberPlate();
    double hourlyChargeRates();
    List<SlotType> getPrefferedSlots();
}
