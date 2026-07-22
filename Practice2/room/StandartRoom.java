package Practice2.room;

public class StandartRoom extends Room {
    public StandartRoom(String id, double pricePerNight ) {
        super(id, pricePerNight );
    }
    @Override
    public double getServiceFee() {
        return 0.05;
    }
}
