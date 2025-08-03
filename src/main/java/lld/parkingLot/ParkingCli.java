package lld.parkingLot;

import lld.parkingLot.dto.ParkingTicket;
import org.apache.commons.lang3.StringUtils;

import java.util.Scanner;

public class ParkingCli {
    public static  void startCli(ParkingManager parkingManager){
        Scanner scanner = new Scanner(System.in);
        System.out.println("please input command, type help");
        boolean quit = false;
        while (!quit){
            String[]command =  scanner.nextLine().split("\\s+");
            try {
                switch (command[0]){
                    case "help":
                        System.out.println("----------------");
                        System.out.println("type : car, bus, motorcycle");
//                        System.out.println("open entry/exit");
//                        System.out.println("close entry/exit plateNumber");
                        System.out.println("show all/free");
                        System.out.println("park vehicleType numberPlate slotId floorId ");
                        System.out.println("calculate numberPlate: amount need to be paid ");
                        System.out.println("pay numberPlate: pay the amount");
                        System.out.println("total");
                        System.out.println("----------------");
                        break;
//                    case "open":
//                        if(command[1].equals("entry")) parkingManager.building.getEntryGate().openTheDoor();
////                        if(command[1].equals("exit")) parkingManager.openExitGate(command[1]);
//                        break;
//                    case "close":
//                        if(command[1].equals("entry")) parkingManager.building.getEntryGate().closeTheDoor();
//                        if(command[1].equals("exit")) parkingManager.building.getExitGate().closeTheDoor();
//                        break;
                    case "show":
                        if(command[1].equals("all")) parkingManager.building.getFloorList().forEach(
                                a -> {
                                    System.out.println("floor " + a.getId());
                                    a.getSlots().forEach(System.out::println);
                                });
                        if(command[1].equals("free")) parkingManager.building.getFloorList().forEach(
                                a -> {
                                    System.out.println("floor " + a.getId());
                                    a.getSlots().stream().filter(b->b.getVehicle()==null).forEach(System.out::println);
                                });
                        break;
                    case  "calculate" :
                        parkingManager.checkAmountToPay(command[1]);
                        break;
                    case "pay":
                        parkingManager.makePayment(command[1]);
                        break;
                    case "park":
                        parkingManager.assignAndPark(command[1], command[2], Integer.parseInt(command[3]), Integer.parseInt(command[4]));
                        break;
                    case "total":
                        System.out.println("total revenue : " + parkingManager.pastRecord.stream().map(ParkingTicket::getMoney).reduce(0.0,Double::sum));
                        break;
                    case "quit":
                        System.out.println("closing the application :-) bye bye !!");
                        quit = true;
                        break;
                    default:
                        if(StringUtils.isNotBlank(command[0]))System.out.println("wrong command " + command[0] + " type help");

                }
            } catch (Exception e) {
                System.out.println("Error :: " + e.getMessage());
//                e.printStackTrace();
            }
        }
    }
}
