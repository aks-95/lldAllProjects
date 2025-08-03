package lld.parkingLot.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Building {
    int id;
    List<Floor> floorList;
    Gate entryGate;
    Gate exitGate;

    public Building() {
        this.id = 1;
        this.floorList = new ArrayList<>();
        this.entryGate = new EntryGate();
        this.exitGate = new ExitGate();
    }
}
