package lld.vendingMachine;

import lld.vendingMachine.dto.Coin;
import lld.vendingMachine.dto.VendingMachine;
import org.apache.commons.lang3.StringUtils;

import java.util.Scanner;

public class VendingMachineManger {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine(4,2);
        System.out.println(vendingMachine);
        vendingMachine.fillTheVendingMachine();
//        System.out.println(vendingMachine);
//        vendingMachine.collectCoin(Coin.TEN);
//        vendingMachine.collectCoin(Coin.TEN);
//        vendingMachine.collectCoin(Coin.TEN);
//        System.out.println(vendingMachine);
//        vendingMachine.dispenseTheItem(2);
//        System.out.println(vendingMachine);

        continousScanner(vendingMachine);
    }

    private static void continousScanner(VendingMachine vendingMachine){
        System.out.println("provided inputs, type help");
        Scanner scanner = new Scanner(System.in);
        boolean quit = false;
        while (!quit){
            try {
                String[] command = scanner.nextLine().split("\\s+");
                switch (command[0]){
                    case "help":
                        System.out.println("help -> get all the help");
                        System.out.println("show coin -> coin status");
                        System.out.println("show item -> item status");
                        System.out.println("insert 2/5/10 -> insert the coin");
                        System.out.println("dispense 0/1..n -> insert the coin");
                        System.out.println("cancel -> cancel the transaction");
                        System.out.println("quit -> quit the flow");
                        System.out.println("state -> current state of vending machine");
                        break;
                    case "show":
                        switch (command[1]) {
                            case "coin":
                                System.out.println("inserted money : " + vendingMachine.getCurrMoney());
                                System.out.println("total money : " + vendingMachine.getTotalMoney());
                                vendingMachine.getCoinQty().forEach((a, b) -> System.out.println(a + " " + b));
                                break;
                            case "item":
                                vendingMachine.getSlots().
                                        forEach(a -> System.out.println("id : " + a.getId() + " qty : " + a.getAvailableQty() + " capcity : " + a.getSlotCapacity() + " item : " + a.getItem().getItemName() + " price : "+ a.getItem().getPrice()));
                                break;
                            default:
                                if(StringUtils.isNotBlank(command[0])) System.out.println("wrong command : " + command[1]);
                        }
                        break;
                    case "insert":
                        vendingMachine.collectCoin(Coin.getCoin(Integer.parseInt(command[1])));
                        break;
                    case "dispense":
                        vendingMachine.dispenseTheItem(Integer.parseInt(command[1]));
                        break;
                    case "state":
                        System.out.println("state : " + vendingMachine.getState());
                        break;
                    case "cancel":
                          vendingMachine.cancelTheTransaction();
                         break;
                    case "quit":
                        quit = true;
                        break;
                    default:
                        if(StringUtils.isNotBlank(command[0])) System.out.println("wrong command : " + command[0]);

                }
            } catch (Exception e) {
                System.out.println("ERROR : " + e.getMessage());

            }


        }

    }

}
