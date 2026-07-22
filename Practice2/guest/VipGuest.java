package Practice2.guest;

import Practice2.room.Room;

public class VipGuest extends Guest {
    public VipGuest(String id, String name, Room room) {
        super(id, name, room);
    }
    @Override
    public double getDiscount() {
        return 0.1;
    }

}
