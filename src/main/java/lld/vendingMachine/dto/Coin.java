package lld.vendingMachine.dto;

import java.util.Arrays;

public enum Coin {
    ONE(1),
    TWO(2),
    FIVE(5),
    TEN(10);
    public final int val;
    Coin(int val){
        this.val = val;
    }
    public  static  Coin getCoin(int val){
        return  Arrays.stream(Coin.values()).filter(a->a.val==val).findFirst().get();
    }
}
