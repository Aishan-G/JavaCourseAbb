package Practice2.room;

public class LuxuryRoom extends Room {
    public LuxuryRoom(String id, double pricePerNight) {
        super(id, pricePerNight);
    }
    @Override
    public double getServiceFee() {
        return 0.2;
    }
}
