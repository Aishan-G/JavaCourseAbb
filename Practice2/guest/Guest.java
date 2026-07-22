package Practice2.guest;

import Practice2.room.Room;

public abstract class Guest {
    private String id;
    protected String name;
    protected Room room;
    public Guest(String id, String name, Room room) {
        this.id = id;
        this.name = name;
        this.room = room;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
    public abstract double getDiscount();
}
