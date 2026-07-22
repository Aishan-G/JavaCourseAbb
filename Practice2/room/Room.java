package Practice2.room;

public abstract class Room {
    private String id;
    protected double pricePerNight;

    public Room(String id, double pricePerNight) {
        this.id = id;
        this.pricePerNight = pricePerNight;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public abstract double getServiceFee();
}
