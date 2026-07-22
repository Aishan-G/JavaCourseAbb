package Practice2.guest;

import Practice2.room.Room;

public class RegularGuest extends Guest {
    public RegularGuest(String id, String name, Room room) {
        super(id, name, room);
    }
    @Override
    public double getDiscount() {
        return 0.02;
    }
}
