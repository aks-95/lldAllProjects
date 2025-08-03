package lld.parkingLot.dto;

public class ExitGate implements Gate {
    DoorStatus doorStatus;
    ExitGate(){
        this.doorStatus = DoorStatus.CLOSED;

    }

    @Override
    public DoorStatus getDoorStatus() {
        return this.doorStatus;
    }

    @Override
    public void openTheDoor() {
        if(doorStatus.equals(DoorStatus.OPEN)) System.out.println("exit door is already open");
        else{
            doorStatus = DoorStatus.OPEN;
            System.out.println("opening the exit door : " + doorStatus);
        }
    }

    @Override
    public void closeTheDoor() {
        System.out.println("closing the exit door ");
        doorStatus = DoorStatus.CLOSED;

    }
}
