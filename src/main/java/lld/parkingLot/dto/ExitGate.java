package lld.parkingLot.dto;

public class ExitGate implements Gate {
    DoorStatus doorStatus;

    @Override
    public DoorStatus getDoorStatus() {
        return this.doorStatus;
    }
    public  void collectFees(){

    }
}
