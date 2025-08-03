package lld.parkingLot.dto;

import lombok.Data;

import java.util.Date;

@Data
public class ParkingTicket {
    int id;
    Vehicle vehicle;
    long starTime;
    long endTime;

    public ParkingTicket(Slot slot, long starTime, Vehicle vehicle, PaymentStatus paymentStatus) {
        this.slot = slot;
        this.starTime = starTime;
        this.vehicle = vehicle;
        this.paymentStatus = paymentStatus;
        this.money = 0;
    }

    Slot slot;
    double money;
    PaymentStatus paymentStatus;
}
