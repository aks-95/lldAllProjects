package lld.parkingLot.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Floor {
    int id;
    List<Slot> slots;

    public Floor( int id) {
        this.slots = new ArrayList<>();
        this.id = id;
    }
}
