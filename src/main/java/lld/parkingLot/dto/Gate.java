package lld.parkingLot.dto;

public interface Gate {
    DoorStatus getDoorStatus();
    void openTheDoor();
    void closeTheDoor();
}
