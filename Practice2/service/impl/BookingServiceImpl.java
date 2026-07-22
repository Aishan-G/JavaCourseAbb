package Practice2.service.impl;

import Practice2.guest.Guest;
import Practice2.room.Room;
import Practice2.service.BookingService;

public class BookingServiceImpl implements BookingService {
    @Override
    public double calculateFinalPrice(Guest guest){
        //Service fee
        double finalPerNightPrice =  guest.getRoom().getPricePerNight() + (guest.getRoom().getPricePerNight() *
                guest.getRoom().getServiceFee());
        //Guest
        double discountPrice = finalPerNightPrice - (finalPerNightPrice * guest.getDiscount());
        return discountPrice;

    }

    @Override
    public double calculateRefundPrice(Guest guest) {
        return 0;
    }
}
