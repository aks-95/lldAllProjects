package lld.vendingMachine.dto;

public enum State {
    idleState,
    hasMoneyState,
    dispensingCoin,
    readyToDispense,
    dispensingItem,
    transactionCancelled,
}
