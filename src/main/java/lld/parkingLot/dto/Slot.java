package lld.parkingLot.dto;


import lombok.Data;

@Data
public class Slot {
    int id;
    SlotType slotType;
    SlotStatus slotStatus;
    Vehicle vehicle;

    public Slot(int id, SlotType slotType, SlotStatus slotStatus) {
        this.id = id;
        this.slotType = slotType;
        this.slotStatus = slotStatus;
    }
}
