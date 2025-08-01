package lld.parkingLot.dto;

public class EntryGate implements Gate {
    DoorStatus doorStatus;

    @Override
    public DoorStatus getDoorStatus() {
        return this.doorStatus;
    }
    public  void printTicket(){
    }
}
