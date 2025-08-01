package lld.parkingLot.dto;

import java.util.Date;

public class ParkingTicket {
    int id;
    Vechicle vechicle;
    Date starTime;
    Date endTime;
    Slot slot;
    double money;
    PaymentStatus paymentStatus;
}
