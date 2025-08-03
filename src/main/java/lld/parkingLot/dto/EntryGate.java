package lld.parkingLot.dto;

public class EntryGate implements Gate {
    DoorStatus doorStatus;
    EntryGate(){
        this.doorStatus = DoorStatus.CLOSED;

    }

    @Override
    public DoorStatus getDoorStatus() {
        return this.doorStatus;
    }

    @Override
    public void openTheDoor() {
        if(doorStatus.equals(DoorStatus.OPEN)) System.out.println("entry door is already open");
        else{
            doorStatus = DoorStatus.OPEN;
            System.out.println("opening the entry door : " + doorStatus);
        }
    }

    @Override
    public void closeTheDoor() {
        System.out.println("closing the entry door ");
        doorStatus = DoorStatus.CLOSED;

    }

}
