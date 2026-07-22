package Practice2.service;

import Practice2.guest.Guest;
import Practice2.room.Room;

public interface BookingService {
     double calculateFinalPrice(Guest guest);

    double calculateRefundPrice(Guest guest);
}
