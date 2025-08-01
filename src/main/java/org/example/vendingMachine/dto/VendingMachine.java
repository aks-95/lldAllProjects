package lld.vendingMachine.dto;

import com.google.gson.Gson;
import lombok.Data;

import java.util.*;

@Data
public class VendingMachine {
    List<Slot> slots;
    State state;
    int totalMoney;
    Map<Coin, Integer> coinQty;// will be used for change
    int currMoney;

    public  VendingMachine(int numberOfSlots, int slotCapacity){
        this.slots = new ArrayList<>();
        this.state = State.idleState;
        this.totalMoney = 0;
        this.coinQty = new HashMap<>();
        for(int i =0; i< numberOfSlots; i++){
            Slot slot = new Slot(i,i,slotCapacity);
            this.slots.add(slot);
        }
    }

   public void fillTheVendingMachine(){
       System.out.println("filling money in machine");
        int count = 0;
        for(Slot slot : this.slots){
            int itemPrice = (int)(Math.random()*40);
            slot.item = new Item(count,"item-"+ count++,itemPrice);
            slot.availableQty = slot.slotCapacity;
        }
        coinQty.put(Coin.ONE, 100);
        coinQty.put(Coin.TWO,  50);
        coinQty.put(Coin.FIVE, 50);
       coinQty.put(Coin.TEN, 0);
        for(Coin coin : coinQty.keySet()){
            this.totalMoney +=  coinQty.get(coin) * coin.val;
        }
        currMoney = 0;

    }

    public void collectCoin(Coin coin){
        System.out.println("inserting coin " + coin + " total coin " + currMoney);
        switch (state){
            case idleState:
            case hasMoneyState:
                handleCoin(coin);
                break;
            case dispensingCoin: throw  new RuntimeException("dispensing coin unable to collect coin");
            case dispensingItem: throw  new RuntimeException("dispensing coin unable to collect coin");
            case transactionCancelled: throw  new RuntimeException("transaction cancelled, unable to collect coin");
        }
    }
    public void dispenseTheItem(int itemNo){
        System.out.println("request to dispense item in slot "  + itemNo);
        if(slots.get(itemNo).availableQty == 0) throw new RuntimeException("item out of stock !!!!!!!!!!, " +
                "select another item or cancel the transaction");
        switch (state){
            case idleState:
                throw  new RuntimeException("please insert coin first");
            case hasMoneyState:
                if(currMoney - slots.get(itemNo).item.price < 0) throw  new RuntimeException("insufficient money for this item!!!!!!!!!!, " +
                        "select another item or cancel the transaction");
                dispenseChange(currMoney - slots.get(itemNo).item.price);
                dipenseItem(itemNo);
                break;
            case dispensingCoin: throw  new RuntimeException("dispensing coin unable to select item");
            case dispensingItem: throw  new RuntimeException("dispensing coin unable to select item");
            case transactionCancelled: throw  new RuntimeException("transaction cancelled, unable to select item");
        }
    }
    public void cancelTheTransaction(){

        switch (state){
            case idleState:
                throw  new RuntimeException("no point of cancelling the transaction, which is not even started yet !!!!");
            case hasMoneyState:
                System.out.println("cancelling the transaction, and refunding the money");
                state =  State.transactionCancelled;
                dispenseChange(currMoney);
                state =  State.idleState;
                break;
            case dispensingCoin: throw  new RuntimeException( state + "cant cancel the trannsaction now ");
            case dispensingItem: throw  new RuntimeException(state + "cant cancel the trannsaction now ");
            case transactionCancelled: throw  new RuntimeException(state + "cant cancel the trannsaction now ");
        }
    }

    private void dipenseItem(int itemNo){
        Slot slot = slots.get(itemNo);

        this.state = State.dispensingItem;
        slot.availableQty--;
        System.out.println("dispensing " + itemNo + " " + slot.item.itemName + " " +slot.item.price);
        this.state = State.idleState;
    }
    private void dispenseChange(int money){
        System.out.println("money need to dispense  " + money);
        this.state = State.dispensingCoin;
        if(totalMoney < money )throw new RuntimeException("Not enough money !!!!!!!!!!, " +
                "select another item or cancel the transaction");
        Coin[]coins = Coin.values();
        Arrays.sort( coins,(a,b) -> Integer.compare(b.val, a.val));

        int i = 0;
        while(i<coins.length && money > 0){
            if(coins[i].val <= money && this.coinQty.get(coins[i]) > 0){
                this.coinQty.put(coins[i], this.coinQty.get(coins[i])-1);
                System.out.println("dispensing coin " + coins[i]);
                money -= coins[i].val;
                totalMoney-=coins[i].val;
//                System.out.println("money left " + money);
            }else{
                i++;
            }
        }
        currMoney = 0;
        this.state = State.readyToDispense;
    }



    private  void handleCoin(Coin coin){
        this.coinQty.put(coin,this.coinQty.get(coin)+1);
        currMoney += coin.val;
        totalMoney+=coin.val;
        this.state = State.hasMoneyState;
        System.out.println("total coin now : " + currMoney);
    }

    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine(20,10);
        vendingMachine.fillTheVendingMachine();
        System.out.println("dddsfd");
    }


    @Override
    public String toString() {
        return  new Gson().toJson(this,this.getClass());
    }
}
