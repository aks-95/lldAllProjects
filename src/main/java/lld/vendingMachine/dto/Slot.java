package lld.vendingMachine.dto;

import lombok.Data;

@Data
public class Slot {
    int id;
    int slotNumber;
    int availableQty;
    int slotCapacity;
    Item item;
    Slot(int id, int slotNumber, int slotCapacity){
        this.id = id;
        this.slotNumber = slotNumber;
        this.slotCapacity = slotCapacity;
    }
}
