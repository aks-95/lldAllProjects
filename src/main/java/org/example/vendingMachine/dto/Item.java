package lld.vendingMachine.dto;

import lombok.Data;

@Data
public class Item {
    int id;
    String itemName;
    int price;// since there is exchange via coin so no decimal allowed
    Item(int id, String itemName, int price){
        this.id = id;
        this.itemName = itemName;
        this.price = price;
    }
}
