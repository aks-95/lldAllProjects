package lld.parkingLot.dto;

import lombok.Data;

import java.util.List;

@Data
public class Building {
    int id;
    List<Floor> floorList;
}
