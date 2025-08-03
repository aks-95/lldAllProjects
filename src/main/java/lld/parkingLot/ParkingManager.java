package lld.parkingLot;

import lld.parkingLot.dto.*;

import java.util.*;


public class ParkingManager {
    Building building;
    // Create a Random object
    Random random ;
    VehicleFactory vehicleFactory;
    List<ParkingTicket> pastRecord;
    Map<String, ParkingTicket> parkingTicketMap;

    ParkingManager(){
        this.building = new Building();
        random = new Random();
        vehicleFactory = new VehicleFactory();
        parkingTicketMap = new HashMap<>();
        pastRecord = new ArrayList<>();
    }

    private  void createParkingLots(int numberFloors, int slotPerFloor){
        for(int i = 0 ; i<numberFloors; i++){
            Floor floor = new Floor(i);
            for(int j = 0; j<slotPerFloor; j++){
                // random slot type
                int slotTypeIndex = random.nextInt(SlotType.values().length);
                floor.getSlots().add(new Slot(j, SlotType.values()[slotTypeIndex], SlotStatus.EMPTY));
            }
            this.building.getFloorList().add(floor);
        }

    }

    public  ParkingTicket generateTicket(){
        return  null;
    }
    public void assignAndPark( String type ,String numberPlate, int slotId,int floorId){
        System.out.println("parking request for " + numberPlate + " " +
                " floor : "  +floorId + " slot id  : " +slotId);
//        if(this.building.getEntryGate().getDoorStatus().equals(DoorStatus.CLOSED)){
//            System.out.println("entry gate is closed , please open it first");
//            return;
//        }
        Slot slot = this.building.getFloorList().get(floorId).getSlots().get(slotId);
        if(slot.getSlotStatus().equals(SlotStatus.FILLED)) throw new RuntimeException(slotId +  " " + floorId + " is not empty, please choose other slot");
        Vehicle vehicle = vehicleFactory.getVehicle(type,numberPlate);
        if(!vehicle.getPreferredSlots().contains(slot.getSlotType())) throw new RuntimeException("slot type is not supported ");
        slot.setVehicle(vehicle);
        slot.setSlotStatus(SlotStatus.FILLED);
        parkingTicketMap.put(numberPlate, new ParkingTicket(slot,System.currentTimeMillis(), vehicle,PaymentStatus.DUE));
        System.out.println(numberPlate +  " parking assigned  -:) !!" );
    }
//    public void openExitGate(String numberPlate){
//        if(!parkingTicketMap.containsKey(numberPlate)) throw  new RuntimeException("invalid number plate, please contact staff");
//        ParkingTicket parkingTicket  = parkingTicketMap.get(numberPlate);
//        if(parkingTicket.getPaymentStatus().equals(PaymentStatus.DUE)) {
//            System.out.println("please pay due amount first");
//            return;
//        }
//        System.out.println("opening the gate for : " + numberPlate );
//        parkingTicketMap.remove(numberPlate);
//        pastRecord.add(parkingTicket);
//        System.out.println("closing the exit gate ");
//    }


    public void checkAmountToPay(String numberPlate){
        System.out.println("checking due amount  : " + numberPlate);
        if(!parkingTicketMap.containsKey(numberPlate)) throw  new RuntimeException("invalid number plate, please contact staff");
        ParkingTicket parkingTicket  = parkingTicketMap.get(numberPlate);
        long currSecond  =   ( System.currentTimeMillis() - parkingTicket.getStarTime()) /1000 ;
        double money = currSecond*parkingTicket.getVehicle().perSecondChargeRates();
        parkingTicket.setEndTime(currSecond);
        parkingTicket.setMoney(money);
        parkingTicket.getSlot().setSlotStatus(SlotStatus.EMPTY);
        parkingTicket.getSlot().setVehicle(null);
        parkingTicket.setPaymentStatus(PaymentStatus.PAYMENT_PROCESS_STARTS);
        System.out.println("total due amount for " + numberPlate + " for " + currSecond + " is " + money + "ruppes") ;
    }
    public void makePayment(String numberPlate){
        System.out.println("request for paying parking money : " + numberPlate);
        if(!parkingTicketMap.containsKey(numberPlate)) throw  new RuntimeException("invalid number plate, please contact staff");
        ParkingTicket parkingTicket  = parkingTicketMap.get(numberPlate);
        if(!parkingTicket.getPaymentStatus().equals(PaymentStatus.PAYMENT_PROCESS_STARTS)) throw new RuntimeException("invalid payment status  : "  + parkingTicket.getPaymentStatus());
        parkingTicket.setPaymentStatus(PaymentStatus.PAID);
        System.out.println("opening the gate for : " + numberPlate );
        parkingTicketMap.remove(numberPlate);
        pastRecord.add(parkingTicket);
        System.out.println("closing the exit gate ");

    }

    public static void main(String[] args) {
        ParkingManager parkingManager = new ParkingManager();
        parkingManager.createParkingLots(2,4);
        ParkingCli.startCli(parkingManager);
    }



}
