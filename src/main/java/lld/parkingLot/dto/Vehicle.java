package lld.parkingLot.dto;

import java.util.List;

public interface Vehicle {
    int getNumberOfWheel();
    String getNumberPlate();
    double perSecondChargeRates();
    List<SlotType> getPreferredSlots();
}
